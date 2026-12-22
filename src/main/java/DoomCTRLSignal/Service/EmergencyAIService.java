
package DoomCTRLSignal.Service;

import DoomCTRLSignal.Model.EmergencyRequest;
import DoomCTRLSignal.Repository.EmergencyRepository;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import org.springframework.stereotype.Service;

@Service
public class EmergencyAIService {

    private final EmergencyRepository emergencyRepository;
    private final ObjectMapper objectMapper;
    private final Client geminiClient;

    public EmergencyAIService(
            EmergencyRepository emergencyRepository) {

        this.emergencyRepository = emergencyRepository;
        this.objectMapper = new ObjectMapper();
        this.geminiClient = new Client();
    }

    public EmergencyRequest analyzeEmergency(Long id) {

        EmergencyRequest request = emergencyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Emergency not found"));

        String prompt = """
                You are an emergency management assistant.

                Analyze this emergency report:

                Description: %s
                Category: %s
                Location: %s
                People affected: %s

                Return ONLY valid JSON in this format:
                {
                  "summary": "Short summary of the emergency",
                  "suggestedCategory": "MEDICAL",
                  "suggestedPriority": "HIGH"
                }

                Category must be one of:
                MEDICAL, FIRE, ACCIDENT, NATURAL_DISASTER, OTHER.

                Priority must be one of:
                LOW, MEDIUM, HIGH, CRITICAL.

                Do not invent missing information.
                """.formatted(
                request.getDescription(),
                request.getCategory(),
                request.getLocation(),
                request.getPeopleAffected()
        );

        try {
            GenerateContentResponse response =
                    geminiClient.models.generateContent(
                            "gemini-3.8-flash",
                            prompt,
                            null
                    );

            String aiResponse = response.text();

            // Remove code fences if Gemini adds them
            aiResponse = aiResponse
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            JsonNode result = objectMapper.readTree(aiResponse);

            request.setAiSummary(result.get("summary").asText());
            request.setAiSuggestedCategory(
                    result.get("suggestedCategory").asText());
            request.setAiSuggestedPriority(
                    result.get("suggestedPriority").asText());

            return emergencyRepository.save(request);

        } catch (Exception e) {
            throw new RuntimeException(
                    "AI analysis failed: " + e.getMessage());
        }
    }
}
