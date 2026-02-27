package service;

import exception.LeaveValidationException;
import model.Employee;
import model.LeaveRequest;
import model.LeaveStatus;
import model.LeaveType;
import policy.LeavePolicy;
import repo.LeaveRepository;

import java.util.EnumMap;
import java.util.Map;

// Composition: LeaveService "owns" policies (has them inside and controls them)
public class LeaveService {
    private final LeaveRepository repository;
    private final Map<LeaveType, LeavePolicy> policies = new EnumMap<>(LeaveType.class);

    public LeaveService(LeaveRepository repository) {
        this.repository = repository;
    }

    public void addPolicy(LeaveType type, LeavePolicy policy) {
        policies.put(type, policy);
    }

    public LeaveRequest applyLeave(LeaveRequest request) {
        Employee emp = request.getEmployee();

        // Basic validation
        if (request.getDays() > emp.getLeaveBalance()) {
            request.setStatus(LeaveStatus.REJECTED);
            repository.save(request);
            throw new LeaveValidationException("Not enough leave balance");
        }

        // Apply policy
        LeavePolicy policy = policies.get(request.getType());
        if (policy == null) throw new LeaveValidationException("No policy registered for " + request.getType());
        policy.validateLeave(emp, request);

        // If valid: deduct + approve
        emp.deductLeave(request.getDays());
        request.setStatus(LeaveStatus.APPROVED);
        repository.save(request);
        return request;
    }

    public void reject(String requestId, String reason) {
        repository.findById(requestId).ifPresent(r -> r.setStatus(LeaveStatus.REJECTED));
    }
}