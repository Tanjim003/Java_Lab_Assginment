import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private ArrayList<Employee> employees;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;

    public Main() {
        employees = new ArrayList<>();
        scanner = new Scanner(System.in);
        dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }

    public void run() {
        System.out.println("     EMPLOYEE LEAVE MANAGEMENT SYSTEM 2025");
        System.out.println("--------------------------------------------------");

        // Take exactly 3 employees as required
        for (int i = 1; i <= 3; i++) {
            System.out.println("\n---------- Employee " + i + " of 3 ----------");
            addEmployee();
        }

        // Display all employees
        displayAllEmployees();

        // Ask if user wants to add more employees
        System.out.print("\nDo you want to add more employees? (yes/no): ");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            addMoreEmployees();
        }

        // Show final report
        displayFinalReport();

        System.out.println("\n---------- Thank you for using the system! ----------");
    }

    private void addEmployee() {
        try {
            // Get employee ID
            System.out.print("Enter Employee ID (EXX1) : ");
            String id = scanner.nextLine();

            // Get employee name
            System.out.print("Enter Full Name (Joxx Dxx): ");
            String name = scanner.nextLine();

            // Get date of birth
            System.out.print("Enter Date of Birth (dd/MM/yyyy): ");
            String dobInput = scanner.nextLine();
            LocalDate dateOfBirth = LocalDate.parse(dobInput, dateFormatter);

            // Get email
            System.out.print("Enter Email (xxx@email.com) : ");
            String email = scanner.nextLine();

            // Get joining date
            System.out.print("Enter Joining Date (dd/MM/yyyy): ");
            String joiningInput = scanner.nextLine();
            LocalDate joiningDate = LocalDate.parse(joiningInput, dateFormatter);

            // Check if joining year is 2025
            if (joiningDate.getYear() != 2025) {
                System.out.println("Warning: Joining date should be in 2025!");
            }

            // Get employee type
            System.out.print("Enter Employee Type (1 = Officer, 2 = Staff): ");
            String typeInput = scanner.nextLine();
            int typeChoice = Integer.parseInt(typeInput);

            EmployeeType employeeType;
            if (typeChoice == 1) {
                employeeType = EmployeeType.OFFICER;
            } else {
                employeeType = EmployeeType.STAFF;
            }

            // Create new employee
            Employee employee = new Employee(id, name, dateOfBirth, email, joiningDate, employeeType);
            employees.add(employee);

            System.out.println("\n Employee Added Successfully!");
            System.out.println("   Vacation Days: " + employee.getVacationDays());
            System.out.println("   Sick Days: " + employee.getSickDays());

        } catch (DateTimeParseException e) {
            System.out.println(" Error: Invalid date format! Please use dd/MM/yyyy");
        } catch (NumberFormatException e) {
            System.out.println(" Error: Invalid input! Please enter numbers correctly");
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    private void addMoreEmployees() {
        boolean adding = true;

        while (adding) {
            System.out.println("\n---------- Add New Employee ----------");
            addEmployee();

            System.out.print("\nDo you want to add another employee? (yes/no): ");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("no")) {
                adding = false;
            }
        }
    }

    private void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("\nNo employees to display!");
            return;
        }

        System.out.println("\n---------- ALL EMPLOYEES ----------");
        System.out.println("Total Employees: " + employees.size());
        System.out.println("----------------------------------------");

        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);
            System.out.println((i + 1) + ". " + emp.toString());
        }
        System.out.println("----------------------------------------");
    }

    private void displayFinalReport() {
        if (employees.isEmpty()) {
            System.out.println("\nNo employees in the system!");
            return;
        }

        System.out.println("\n---------- FINAL REPORT ----------");


        System.out.println("\nEMPLOYEE DETAILS:");
        System.out.println("----------------------------------------");

        int officerCount = 0;
        int staffCount = 0;
        int totalVacation = 0;
        int totalSick = 0;

        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);

            System.out.println("Employee " + (i + 1) + ":");
            System.out.println("   ID: " + emp.getId());
            System.out.println("   Name: " + emp.getName());
            System.out.println("   Email: " + emp.getEmail());
            System.out.println("   Type: " + emp.getEmployeeType());
            System.out.println("   Joining Date: " + emp.getFormattedJoiningDate());
            System.out.println("   Vacation Days: " + emp.getVacationDays());
            System.out.println("   Sick Days: " + emp.getSickDays());
            System.out.println("   Total Leave: " + (emp.getVacationDays() + emp.getSickDays()));
            System.out.println();


            if (emp.getEmployeeType() == EmployeeType.OFFICER) {
                officerCount++;
            } else {
                staffCount++;
            }

            totalVacation = totalVacation + emp.getVacationDays();
            totalSick = totalSick + emp.getSickDays();
        }

        System.out.println("--------- STATISTICS ----------");
        System.out.println("Total Employees: " + employees.size());
        System.out.println("Total Officers: " + officerCount);
        System.out.println("Total Staff: " + staffCount);
        System.out.println("----------------------------------------");
        System.out.println("Total Vacation Days: " + totalVacation);
        System.out.println("Total Sick Days: " + totalSick);
        System.out.println("Total Leave Days: " + (totalVacation + totalSick));

//        if (employees.size() > 0) {
//            double averageLeave = (double)(totalVacation + totalSick) / employees.size();
//            System.out.println("Average Leave per Employee: " + String.format("%.1f", averageLeave) + " days");
//        }

        System.out.println("-------------------------------------------");
    }

    // Search employee by ID
    private void searchEmployee() {
        System.out.print("\nEnter Employee ID to search: ");
        String searchId = scanner.nextLine();

        boolean found = false;

        for (Employee emp : employees) {
            if (emp.getId().equalsIgnoreCase(searchId)) {
                System.out.println("\n Employee Found:");
                System.out.println("   ID: " + emp.getId());
                System.out.println("   Name: " + emp.getName());
                System.out.println("   Type: " + emp.getEmployeeType());
                System.out.println("   Joining Date: " + emp.getFormattedJoiningDate());
                System.out.println("   Vacation Days: " + emp.getVacationDays());
                System.out.println("   Sick Days: " + emp.getSickDays());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(" No employee found with ID: " + searchId);
        }
    }


    private void showMenu() {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Display All Employees");
            System.out.println("2. Search Employee by ID");
            System.out.println("3. Add New Employee");
            System.out.println("4. Show Final Report");
            System.out.println("5. Exit");
            System.out.print("Choose option (1-5): ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                displayAllEmployees();
            } else if (choice.equals("2")) {
                searchEmployee();
            } else if (choice.equals("3")) {
                addEmployee();
            } else if (choice.equals("4")) {
                displayFinalReport();
            } else if (choice.equals("5")) {
                exit = true;
                System.out.println("\nThank you for using the system!");
            } else {
                System.out.println(" Invalid option! Please choose 1-5.");
            }
        }
    }

    public static void main(String[] args) {
        Main system = new Main();
        system.run();

    }
}