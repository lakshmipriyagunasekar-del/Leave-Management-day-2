package model;

public class ContractEmployee extends Employee {
    public ContractEmployee(String employeeId, String name) {
        super(employeeId, name);
    }

    @Override
    public int calculateMaxAllowedLeave() {
        return 10; // Contract: 10
    }
}