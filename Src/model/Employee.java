package model;

public abstract class Employee {
    private final String employeeId;
    private final String name;
    protected int leaveBalance;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
        this.leaveBalance = calculateMaxAllowedLeave(); // simple: start full
    }

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public int getLeaveBalance() { return leaveBalance; }

    public void deductLeave(int days) {
        this.leaveBalance -= days;
    }

    public abstract int calculateMaxAllowedLeave();
}