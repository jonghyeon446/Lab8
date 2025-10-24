import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class DataFileWriter {
    public void writeDataFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Example data file");
            writer.newLine();
            System.out.println("✅ File written successfully: " + filename);
        } catch (IOException e) {
            System.out.println("⚠️ Error writing file: " + filename);
            e.printStackTrace();
        }
    }
}
