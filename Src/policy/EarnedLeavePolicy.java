package policy;

import exception.LeaveValidationException;
import model.Employee;
import model.LeaveRequest;
import model.PermanentEmployee;

public class EarnedLeavePolicy implements LeavePolicy {
    @Override
    public void validateLeave(Employee employee, LeaveRequest request) {
        if (request.getDays() <= 0) throw new LeaveValidationException("Days must be > 0");
        if (!(employee instanceof PermanentEmployee))
            throw new LeaveValidationException("Earned leave only for Permanent employees");
        if (request.getDays() < 2)
            throw new LeaveValidationException("Earned leave minimum 2 days (simple rule)");
    }
}