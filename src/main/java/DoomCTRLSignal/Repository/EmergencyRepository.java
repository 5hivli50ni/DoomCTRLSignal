package DoomCTRLSignal.Repository;

import java.util.List;
import DoomCTRLSignal.Model.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmergencyRepository
        extends JpaRepository<EmergencyRequest, Long> {

    // Find requests by status
    List<EmergencyRequest> findByStatus(String status);

    // Find requests by category
    List<EmergencyRequest> findByCategory(String category);

    // Find requests by priority
    List<EmergencyRequest> findByPriority(String priority);

    // Find requests by status and priority
    List<EmergencyRequest> findByStatusAndPriority(
            String status, String priority);
}
