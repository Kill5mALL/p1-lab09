import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task6 {
    public static void main(String[] args) {
        try {
            System.out.println("Latin letters in input.txt: " + numberOfLatinCharacters("input.txt"));
        } catch (IOException | IllegalArgumentException | NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static long numberOfLatinCharacters(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("File name is null");
        }
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("File name is empty");
        }
        long count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            int c;
            while ((c = reader.read()) != -1) {
                if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                    count++;
                }
            }
        }
        return count;
    }
}
