package model;

public class PermanentEmployee extends Employee {
    public PermanentEmployee(String employeeId, String name) {
        super(employeeId, name);
    }

    @Override
    public int calculateMaxAllowedLeave() {
        return 20; // Permanent: 20
    }
}