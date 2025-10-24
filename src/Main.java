public class Main {
    public static void main(String[] args) {
        DataFileWriter writer = new DataFileWriter();
        writer.writeDataFile("data.txt", 10);

        DataFileReader reader = new DataFileReader();
        reader.readDataFile("data.txt");
    }
}
