package DoomCTRLSignal.Service;

import DoomCTRLSignal.Model.EmergencyRequest;
import DoomCTRLSignal.Repository.EmergencyRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmergencyService {

    private final EmergencyRepository emergencyRepository;

    // Constructor
    public EmergencyService(EmergencyRepository emergencyRepository) {
        this.emergencyRepository = emergencyRepository;
    }

    // Save a new emergency request
    public EmergencyRequest createRequest(EmergencyRequest request) {
        return emergencyRepository.save(request);
    }

    // Get all emergency requests
    public List<EmergencyRequest> getAllRequests() {
        return emergencyRepository.findAll();
    }

    // Get a request using its ID
    public Optional<EmergencyRequest> getRequestById(Long id) {
        return emergencyRepository.findById(id);
    }

    // Get requests by status
    public List<EmergencyRequest> getRequestsByStatus(String status) {
        return emergencyRepository.findByStatus(status);
    }

    // Update the status of a request
    public EmergencyRequest updateStatus(Long id, String newStatus) {

        EmergencyRequest request = emergencyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        request.setStatus(newStatus);

        return emergencyRepository.save(request);
    }
}
