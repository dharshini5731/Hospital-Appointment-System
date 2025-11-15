import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalService service = new HospitalService();

        while (true) {
            System.out.println("\n===== Hospital System (CSV Version) =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Doctors");
            System.out.println("3. View Patients");
            System.out.println("4. Book Appointment");
            System.out.println("5. View Appointments");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> service.addPatient();
                case 2 -> service.viewDoctors();
                case 3 -> service.viewPatients();
                case 4 -> service.bookAppointment();
                case 5 -> service.viewAppointments();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
