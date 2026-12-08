import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Task8 {
    public static void main(String[] args) {
        try {
            cypher("input.txt", "encrypted.txt", (byte) 42);
            cypher("encrypted.txt", "decrypted.txt", (byte) 42);
            System.out.println("input.txt -> encrypted.txt -> decrypted.txt: done");
        } catch (IOException | IllegalArgumentException | NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void cypher(String source, String destination, byte key) throws IOException {
        if (source == null || destination == null) {
            throw new NullPointerException("File name is null");
        }
        if (source.isEmpty() || destination.isEmpty()) {
            throw new IllegalArgumentException("File name is empty");
        }
        if (source.equals(destination)) {
            throw new IllegalArgumentException("Source and destination are the same file");
        }
        try (FileInputStream in = new FileInputStream(source);
             FileOutputStream out = new FileOutputStream(destination)) {
            byte[] buffer = new byte[1024];
            int n;
            while ((n = in.read(buffer)) != -1) {
                for (int i = 0; i < n; i++) {
                    buffer[i] = (byte) (buffer[i] ^ key);
                }
                out.write(buffer, 0, n);
            }
        }
    }
}
