import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MembershipCheck {
    private List<Member> members = new ArrayList<>();
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public MembershipCheck(String filePath) throws IOException {
        loadMembers(filePath);
    }

    private void loadMembers(String filePath) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(Paths.get(filePath))){
            String line;
            line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length != 7) continue;

                Member m = new Member(
                        parts[0],
                        parts[1],
                        parts[2],
                        parts[3],
                        LocalDate.parse(parts[4], dateFormatter),
                        LocalDate.parse(parts[5], dateFormatter),
                        parts[6]
                );
                members.add(m);
            }
        }
    }
    public Member findMember(String input) {
        return members.stream()
                .filter(m -> m.getName().equalsIgnoreCase(input) || m.getPersonalNumber().equals(input))
                .findFirst()
                .orElse(null);
    }
    public boolean isCurrentMember(Member m) {
        return m.getLastPaymentDate().isAfter(LocalDate.now().minusYears(1));

    }
}
