import java.util.*;
import java.io.*;

public class HospitalService {

    private List<Doctor> doctors = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();

    private final String DOCTOR_FILE = "doctors.csv";
    private final String PATIENT_FILE = "patients.csv";
    private final String APPOINTMENT_FILE = "appointments.csv";

    private Scanner sc = new Scanner(System.in);

    public HospitalService() {
        loadDoctors();
        loadPatients();
        loadAppointments();
    }

    private void loadDoctors() {
        List<String[]> data = CSVUtil.readCSV(DOCTOR_FILE);
        if (data.isEmpty()) {
            doctors.add(new Doctor(1, "Dr. Kumar", "Cardiologist"));
            doctors.add(new Doctor(2, "Dr. Priya", "Dermatologist"));
            doctors.add(new Doctor(3, "Dr. Ramesh", "Orthopedic"));
            saveDoctors();
        } else {
            for (String[] row : data) doctors.add(Doctor.fromCSV(row));
        }
    }

    private void loadPatients() {
        List<String[]> data = CSVUtil.readCSV(PATIENT_FILE);
        for (String[] row : data) patients.add(Patient.fromCSV(row));
    }

    private void loadAppointments() {
        List<String[]> data = CSVUtil.readCSV(APPOINTMENT_FILE);
        for (String[] row : data) appointments.add(Appointment.fromCSV(row));
    }

    private void saveDoctors() {
        List<String[]> data = new ArrayList<>();
        for (Doctor d : doctors) data.add(d.toCSV());
        CSVUtil.writeCSV(DOCTOR_FILE, data);
    }

    private void savePatients() {
        List<String[]> data = new ArrayList<>();
        for (Patient p : patients) data.add(p.toCSV());
        CSVUtil.writeCSV(PATIENT_FILE, data);
    }

    private void saveAppointments() {
        List<String[]> data = new ArrayList<>();
        for (Appointment a : appointments) data.add(a.toCSV());
        CSVUtil.writeCSV(APPOINTMENT_FILE, data);
    }

    public void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        patients.add(new Patient(id, name, age));
        savePatients();
        System.out.println("Patient added successfully!\n");
    }

    public void viewDoctors() {
        System.out.println("\nList of Doctors:");
        doctors.forEach(System.out::println);
    }

    public void viewPatients() {
        System.out.println("\nList of Patients:");
        patients.forEach(System.out::println);
    }

    public void bookAppointment() {
        System.out.println("\n--- Book Appointment ---");
        viewDoctors();
        System.out.print("Choose Doctor ID: ");
        int did = sc.nextInt();

        viewPatients();
        System.out.print("Choose Patient ID: ");
        int pid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Time Slot (e.g., 10:00 AM): ");
        String time = sc.nextLine();

        for (Appointment app : appointments) {
            if (app.getDoctorId() == did && app.getTime().equals(time)) {
                System.out.println("❌ Time slot already booked!");
                return;
            }
        }

        appointments.add(new Appointment(did, pid, time));
        saveAppointments();
        System.out.println("✔ Appointment booked successfully!\n");
    }

    public void viewAppointments() {
        System.out.println("\n--- All Appointments ---");
        appointments.forEach(System.out::println);
    }
}
