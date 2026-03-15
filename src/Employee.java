import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Employee {
    private String id;
    private String name;
    private LocalDate dateOfBirth;
    private String email;
    private LocalDate joiningDate;
    private EmployeeType employeeType;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Employee(String id, String name, LocalDate dateOfBirth, String email,
                    LocalDate joiningDate, EmployeeType employeeType) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.joiningDate = joiningDate;
        this.employeeType = employeeType;
    }

    public int getVacationDays() {
        int totalVacationDays;
        if (employeeType == EmployeeType.OFFICER) {
            totalVacationDays = 15;
        } else {
            totalVacationDays = 10;
        }
        return calculateLeave(totalVacationDays);
    }

    public int getSickDays() {
        int totalSickDays;
        if (employeeType == EmployeeType.OFFICER) {
            totalSickDays = 10;
        } else {
            totalSickDays = 7;
        }
        return calculateLeave(totalSickDays);
    }

    private int calculateLeave(int totalLeaveDays) {

        LocalDate endOfYear = LocalDate.of(2025, 12, 31);
        long daysBetween = ChronoUnit.DAYS.between(joiningDate, endOfYear);
        daysBetween = daysBetween + 1;

        int daysInYear;
        if (Year.isLeap(2025)) {
            daysInYear = 366;
        } else {
            daysInYear = 365;
        }

        double result = (daysBetween * totalLeaveDays);
        result = result / daysInYear;

        int leaveDays;
        if (result < 0.5) {
            leaveDays = (int) Math.floor(result);
        } else {
            leaveDays = (int) Math.ceil(result);
        }

        return leaveDays;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public String getEmail() { return email; }
    public LocalDate getJoiningDate() { return joiningDate; }
    public EmployeeType getEmployeeType() { return employeeType; }

    public String getFormattedJoiningDate() {
        return joiningDate.format(DATE_FORMATTER);
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Name: " + name +
                " | Type: " + employeeType +
                " | Joining: " + getFormattedJoiningDate() +
                " | Vacation: " + getVacationDays() +
                " | Sick: " + getSickDays();
    }
}