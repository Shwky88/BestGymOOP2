import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            MembershipCheck mc = new MembershipCheck("members.txt");
            PTlog logger = new PTlog("ptlog.txt");

            while (true) {
                System.out.println("Enter personal number or name (or type exit):");
                String input = sc.nextLine();

                if (input.equalsIgnoreCase("exit")) {
                    System.out.println("Bye");
                    break;
                }
                Member m = mc.findMember(input);

                if (m == null) {
                    System.out.println("Person not found");
                } else if (mc.isCurrentMember(m)) {
                    System.out.println(m.getName() + " is a current member");
                    logger.logVisit(m);
                } else {
                    System.out.println(m.getName() + " is a former member");
                }
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("System error" + e.getMessage());
        }
    }
}