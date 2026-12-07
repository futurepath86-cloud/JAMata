
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.Properties;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your FuturePath admin password: ");
        String password = scanner.nextLine();

        if (password.isBlank()) {
            System.out.println("Password cannot be empty.");
            return;
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode(password);

        Properties properties = new Properties();
        properties.setProperty("admin.password-hash", hash);

        Path file = Path.of(
            System.getProperty("user.home"),
            ".futurepath-admin.properties"
        );

        try (var output = Files.newOutputStream(file)) {
            properties.store(output, "FuturePath private admin credentials");
        }

        System.out.println("Password hash saved successfully!");
        System.out.println("Saved privately on your computer.");
        System.out.println("Hash length: " + hash.length());

        password = null;
    }
}
