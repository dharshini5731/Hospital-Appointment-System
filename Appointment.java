public class Appointment {
    private int doctorId;
    private int patientId;
    private String time;

    public Appointment(int doctorId, int patientId, String time) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.time = time;
    }

    public int getDoctorId() { return doctorId; }
    public int getPatientId() { return patientId; }
    public String getTime() { return time; }

    @Override
    public String toString() {
        return "Doctor ID: " + doctorId +
                ", Patient ID: " + patientId +
                ", Time: " + time;
    }

    public String[] toCSV() {
        return new String[]{String.valueOf(doctorId), String.valueOf(patientId), time};
    }

    public static Appointment fromCSV(String[] row) {
        return new Appointment(Integer.parseInt(row[0]), Integer.parseInt(row[1]), row[2]);
    }
}
