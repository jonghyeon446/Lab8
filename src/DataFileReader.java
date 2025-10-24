import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class DataFileReader {

    public ArrayList<double[]> readDataFile(String filename) {
        ArrayList<double[]> dataList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                double[] values = new double[6];
                for (int i = 0; i < 6; i++) {
                    values[i] = Double.parseDouble(parts[i]);
                }
                dataList.add(values);
            }
            System.out.println("Data file read successfully: " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file: " + filename);
            e.printStackTrace();
        }
        return dataList;
    }
}
