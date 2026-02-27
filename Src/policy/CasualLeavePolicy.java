package policy;

import exception.LeaveValidationException;
import model.Employee;
import model.LeaveRequest;

public class CasualLeavePolicy implements LeavePolicy {
    @Override
    public void validateLeave(Employee employee, LeaveRequest request) {
        if (request.getDays() <= 0) throw new LeaveValidationException("Days must be > 0");
        if (request.getDays() > 3) throw new LeaveValidationException("Casual leave max 3 days per request");
    }
}