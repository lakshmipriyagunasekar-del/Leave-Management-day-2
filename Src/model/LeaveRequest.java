package model;

// Association: LeaveRequest -> Employee (has-a employee reference)
public class LeaveRequest {
    private final String requestId;
    private final Employee employee;
    private final LeaveType type;
    private final int days;
    private final String reason;

    private LeaveStatus status = LeaveStatus.PENDING;

    public LeaveRequest(String requestId, Employee employee, LeaveType type, int days, String reason) {
        this.requestId = requestId;
        this.employee = employee;
        this.type = type;
        this.days = days;
        this.reason = reason;
    }

    public String getRequestId() { return requestId; }
    public Employee getEmployee() { return employee; }
    public LeaveType getType() { return type; }
    public int getDays() { return days; }
    public String getReason() { return reason; }

    public LeaveStatus getStatus() { return status; }
    public void setStatus(LeaveStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "LeaveRequest{" +
                "requestId='" + requestId + '\'' +
                ", employee=" + employee.getName() +
                ", type=" + type +
                ", days=" + days +
                ", status=" + status +
                ", reason='" + reason + '\'' +
                '}';
    }
}