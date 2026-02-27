package policy;

import exception.LeaveValidationException;
import model.Employee;
import model.LeaveRequest;

public class SickLeavePolicy implements LeavePolicy {
    @Override
    public void validateLeave(Employee employee, LeaveRequest request) {
        if (request.getDays() <= 0) throw new LeaveValidationException("Days must be > 0");
        if (request.getDays() > 7) throw new LeaveValidationException("Sick leave max 7 days per request (simple rule)");
        if (request.getReason() == null || request.getReason().trim().isEmpty())
            throw new LeaveValidationException("Sick leave must include a reason");
    }
}