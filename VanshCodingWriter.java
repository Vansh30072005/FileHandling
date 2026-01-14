package in.Vanshcoding.FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class VanshCodingWriter {
    public static void main(String[] args) {
        String fileName = "java-course.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("This is the best java course.\n");
            for (int i = 0; i < 10000; i++) {
                writer.write('*');
            }
            writer.flush();
            System.out.println("File Written Successfully");
        } catch (IOException exception) {
            System.out.printf("exception occurred %s\n", exception.getMessage());
        }

    }
}