public class Patient {
    private int id;
    private String name;
    private int age;

    public Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return id + ". " + name + " (Age: " + age + ")";
    }

    public String[] toCSV() {
        return new String[]{String.valueOf(id), name, String.valueOf(age)};
    }

    public static Patient fromCSV(String[] row) {
        return new Patient(Integer.parseInt(row[0]), row[1], Integer.parseInt(row[2]));
    }
}
