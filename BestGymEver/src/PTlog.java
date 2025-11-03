import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;

public class PTlog {
    private String logFile;

    public PTlog(String logFile) {
        this.logFile = logFile;
    }

    public void logVisit(Member m) throws IOException {
        String entry = m.getName() + ";" + m.getPersonalNumber() + ";" + LocalDate.now().toString() + ";";

        Path path = Paths.get(logFile);

        if (!Files.exists(path)) {
            String header = "Name;PersonalNumber;VisitDate";
            Files.write(path, header.getBytes(), StandardOpenOption.CREATE);
        }
        Files.write(path, entry.getBytes(), StandardOpenOption.APPEND);
    }
}
