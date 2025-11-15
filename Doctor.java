public class Doctor {
    private int id;
    private String name;
    private String specialization;

    public Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }

    @Override
    public String toString() {
        return id + ". " + name + " (" + specialization + ")";
    }

    public String[] toCSV() {
        return new String[]{String.valueOf(id), name, specialization};
    }

    public static Doctor fromCSV(String[] row) {
        return new Doctor(Integer.parseInt(row[0]), row[1], row[2]);
    }
}
