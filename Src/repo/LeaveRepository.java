package repo;

import model.LeaveRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Aggregation: repository holds a list of requests
public class LeaveRepository {
    private final List<LeaveRequest> requests = new ArrayList<>();

    public void save(LeaveRequest request) {
        requests.add(request);
    }

    public Optional<LeaveRequest> findById(String requestId) {
        return requests.stream().filter(r -> r.getRequestId().equals(requestId)).findFirst();
    }

    public List<LeaveRequest> findAll() {
        return new ArrayList<>(requests);
    }
}