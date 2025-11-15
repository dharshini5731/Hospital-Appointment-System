import java.io.*;
import java.util.*;

public class CSVUtil {

    public static List<String[]> readCSV(String filename) {
        List<String[]> data = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return data;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line.split(","));
            }
        } catch (Exception e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }

        return data;
    }

    public static void writeCSV(String filename, List<String[]> data) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (String[] row : data) {
                pw.println(String.join(",", row));
            }
        } catch (Exception e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }
    }
}
