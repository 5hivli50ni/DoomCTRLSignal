
package DoomCTRLSignal.Controller;

import DoomCTRLSignal.Model.EmergencyRequest;
import DoomCTRLSignal.Service.EmergencyService;
import DoomCTRLSignal.Service.EmergencyAIService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emergencies")
@CrossOrigin(origins = "*")
public class EmergencyController {

    private final EmergencyService emergencyService;
    private final EmergencyAIService emergencyAIService;

    public EmergencyController(
            EmergencyService emergencyService,
            EmergencyAIService emergencyAIService) {

        this.emergencyService = emergencyService;
        this.emergencyAIService = emergencyAIService;
    }

    // Submit a new SOS request
    @PostMapping
    public EmergencyRequest createRequest(
            @RequestBody EmergencyRequest request) {
        return emergencyService.createRequest(request);
    }

    // Get all SOS requests
    @GetMapping
    public List<EmergencyRequest> getAllRequests() {
        return emergencyService.getAllRequests();
    }

    // Get a particular SOS request
    @GetMapping("/{id}")
    public EmergencyRequest getRequestById(@PathVariable Long id) {
        return emergencyService.getRequestById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }

    // Get requests by status
    @GetMapping("/status/{status}")
    public List<EmergencyRequest> getRequestsByStatus(
            @PathVariable String status) {
        return emergencyService.getRequestsByStatus(status);
    }

    // Update request status
    @PutMapping("/{id}/status")
    public EmergencyRequest updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return emergencyService.updateStatus(id, status);
    }

    // AI analysis of an emergency
    @PostMapping("/{id}/analyze")
    public EmergencyRequest analyzeEmergency(@PathVariable Long id) {
        return emergencyAIService.analyzeEmergency(id);
    }
}
