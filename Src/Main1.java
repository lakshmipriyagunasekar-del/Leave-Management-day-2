import java.util.Scanner;
import model.*;
import policy.*;
import repo.LeaveRepository;
import service.LeaveService;

public class Main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Repo + Service
        LeaveRepository repo = new LeaveRepository();
        LeaveService service = new LeaveService(repo);

        // Register policies
        service.addPolicy(LeaveType.CASUAL, new CasualLeavePolicy());
        service.addPolicy(LeaveType.SICK, new SickLeavePolicy());
        service.addPolicy(LeaveType.EARNED, new EarnedLeavePolicy());

        System.out.println("==== Leave Management System ====");

        // Employee Details
        System.out.print("Enter Employee ID: ");
        String empId = sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.println("Select Employee Type:");
        System.out.println("1. Permanent");
        System.out.println("2. Contract");
        int empChoice = sc.nextInt();
        sc.nextLine(); // consume newline

        Employee employee;

        if (empChoice == 1) {
            employee = new PermanentEmployee(empId, name);
        } else {
            employee = new ContractEmployee(empId, name);
        }

        System.out.println("Initial Leave Balance: " + employee.getLeaveBalance());

        // Leave Details
        System.out.println("\nSelect Leave Type:");
        System.out.println("1. CASUAL");
        System.out.println("2. SICK");
        System.out.println("3. EARNED");
        int leaveChoice = sc.nextInt();
        sc.nextLine();

        LeaveType leaveType;

        switch (leaveChoice) {
            case 1:
                leaveType = LeaveType.CASUAL;
                break;
            case 2:
                leaveType = LeaveType.SICK;
                break;
            case 3:
                leaveType = LeaveType.EARNED;
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Reason: ");
        String reason = sc.nextLine();

        LeaveRequest request =
                new LeaveRequest("R001", employee, leaveType, days, reason);

        try {
            System.out.println("\nProcessing Leave...");
            LeaveRequest result = service.applyLeave(request);
            System.out.println("Leave Approved!");
            System.out.println(result);
            System.out.println("Remaining Balance: " + employee.getLeaveBalance());
        } catch (Exception e) {
            System.out.println("Leave Rejected: " + e.getMessage());
        }

        System.out.println("\nAll Requests in Repository:");
        for (LeaveRequest r : repo.findAll()) {
            System.out.println(r);
        }

        sc.close();
    }
}