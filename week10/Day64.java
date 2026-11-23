
import java.time.*;
import java.time.format.DateTimeFormatter;

// Employee class
class DateTimeEmployee {

    int employeeId;
    String employeeName;
    LocalDate joiningDate;

    // Constructor
    public DateTimeEmployee(int employeeId, String employeeName, LocalDate joiningDate) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.joiningDate = joiningDate;
    }

    // Display employee details
    public void displayEmployeeDetails() {

        System.out.println("\nEmployee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Joining Date: " + joiningDate);

        Period experience = Period.between(joiningDate, LocalDate.now());

        System.out.println("Experience:");
        System.out.println("Years: " + experience.getYears());
        System.out.println("Months: " + experience.getMonths());
        System.out.println("Days: " + experience.getDays());
    }
}

// Main class
public class Day64 {

    // Part D: Appointment validation
    public static boolean isAppointmentInFuture(LocalDateTime appointment) {
        return appointment.isAfter(LocalDateTime.now());
    }

    // Part G: Calculate employee experience
    public static Period calculateExperience(LocalDate joiningDate) {
        return Period.between(joiningDate, LocalDate.now());
    }

    public static void main(String[] args) {

        // Part A: Employee joining date
        System.out.println("===== PART A: EMPLOYEE DETAILS =====");

        DateTimeEmployee emp1 = new DateTimeEmployee(
                101,
                "Rahul",
                LocalDate.of(2020, 5, 15)
        );

        emp1.displayEmployeeDetails();


        // Part B: Appointment scheduling
        System.out.println("\n===== PART B: APPOINTMENT SCHEDULING =====");

        LocalDate appointmentDate = LocalDate.of(2026, 12, 10);

        LocalTime appointmentTime = LocalTime.of(14, 30);

        LocalDateTime appointmentDateTime =
                LocalDateTime.of(appointmentDate, appointmentTime);

        LocalDateTime endingDateTime =
                appointmentDateTime.plusMinutes(90);

        System.out.println("Appointment Start: " + appointmentDateTime);
        System.out.println("Appointment End: " + endingDateTime);


        // Part C: Date and time formatting
        System.out.println("\n===== PART C: DATE AND TIME FORMATTING =====");

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern("hh:mm a");

        DateTimeFormatter dateTimeFormatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy, hh:mm a");

        System.out.println("Formatted Date: " +
                appointmentDate.format(dateFormatter));

        System.out.println("Formatted Time: " +
                appointmentTime.format(timeFormatter));

        System.out.println("Formatted Date and Time: " +
                appointmentDateTime.format(dateTimeFormatter));


        // Part D: Appointment validation
        System.out.println("\n===== PART D: APPOINTMENT VALIDATION =====");

        LocalDateTime futureAppointment =
                LocalDateTime.of(2026, 12, 10, 14, 30);

        LocalDateTime pastAppointment =
                LocalDateTime.of(2025, 1, 10, 10, 0);

        System.out.println("Future Appointment: " +
                isAppointmentInFuture(futureAppointment));

        System.out.println("Past Appointment: " +
                isAppointmentInFuture(pastAppointment));


        // Part E: Time zone conversion
        System.out.println("\n===== PART E: TIME ZONE CONVERSION =====");

        ZonedDateTime kolkataTime = ZonedDateTime.of(
                2026, 12, 10,
                14, 30, 0, 0,
                ZoneId.of("Asia/Kolkata")
        );

        ZonedDateTime londonTime =
                kolkataTime.withZoneSameInstant(ZoneId.of("Europe/London"));

        ZonedDateTime newYorkTime =
                kolkataTime.withZoneSameInstant(ZoneId.of("America/New_York"));

        System.out.println("Kolkata Time: " + kolkataTime);
        System.out.println("London Time: " + londonTime);
        System.out.println("New York Time: " + newYorkTime);


        // Part G: Bonus challenge
        System.out.println("\n===== PART G: BONUS CHALLENGE =====");

        LocalDate joiningDate1 = LocalDate.of(2020, 5, 15);
        LocalDate joiningDate2 = LocalDate.of(2022, 8, 20);
        LocalDate joiningDate3 = LocalDate.of(2024, 1, 10);

        System.out.println("Employee 1 Experience: " +
                calculateExperience(joiningDate1));

        System.out.println("Employee 2 Experience: " +
                calculateExperience(joiningDate2));

        System.out.println("Employee 3 Experience: " +
                calculateExperience(joiningDate3));
    }
}

/*

Q1. What is the difference between Period and Duration?

Answer:

Period represents the difference between dates in terms of years, months and days.

Duration represents the amount of elapsed time in hours, minutes, seconds and nanoseconds.

Example:

Period.ofMonths(2) represents two calendar months.

Duration.ofHours(2) represents two hours.

Q2. Why is LocalDateTime not sufficient when scheduling an international meeting?

Answer:

LocalDateTime does not contain any time-zone information.

For example, 2:30 PM in India and 2:30 PM in London represent different actual moments.

For international meetings, ZonedDateTime should be used because it includes date, time and time-zone information.

Q3. What is the difference between withZoneSameInstant() and changing the local date/time manually?

Answer:

withZoneSameInstant() converts a date and time into another time zone while preserving the actual instant.

Changing the local date/time manually can change the actual instant because it does not automatically preserve the original moment.

Q4. Why does DateTimeFormatter use uppercase MM for months and lowercase mm for minutes?

Answer:

Java uses different formatting symbols for months and minutes.

MM represents the month.

mm represents minutes.

For example:

dd/MM/yyyy → 10/12/2026

hh:mm a → 02:30 PM

Q5. Why is LocalDate immutable, and what happens when you call plusDays(5)?

Answer:

LocalDate is immutable, meaning its original value cannot be changed after creation.

When we call plusDays(5), Java returns a new LocalDate object containing the updated date. The original date remains unchanged.
 */