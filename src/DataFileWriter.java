import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class DataFileWriter {
    public void writeDataFile(String filename, int numRows) {
        Random random = new Random();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (int i = 0; i < numRows; i++) {
                int a = random.nextInt(100);
                int b = random.nextInt(100);
                int c = random.nextInt(10) - 5;
                int d = random.nextInt(20);
                double e = 10 + random.nextDouble() * 5;
                double f = 99 + random.nextDouble() * 3;

                String line = String.format("%d %d %d %d %.2f %.3f", a, b, c, d, e, f);
                writer.write(line);
                writer.newLine();
            }
            System.out.println("✅ Wrote " + numRows + " rows to " + filename);
        } catch (IOException e) {
            System.out.println("⚠️ Error writing to file: " + filename);
            e.printStackTrace();
        }
    }
}