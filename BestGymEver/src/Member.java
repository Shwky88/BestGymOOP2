import java.time.LocalDate;

public class Member {
    private String name;
    private String address;
    private String email;
    private String personalNumber;
    private LocalDate signupDate;
    private LocalDate lastPaymentDate;
    private String membershipType;

    public Member(String name, String address, String email, String personalNumber, LocalDate signupDate, LocalDate lastPaymentDate, String membershipType) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.personalNumber = personalNumber;
        this.signupDate = signupDate;
        this.lastPaymentDate = lastPaymentDate;
        this.membershipType = membershipType;
    }

    public String getName() {
        return name;
    }
    public String getPersonalNumber() {
        return personalNumber;
    }
    public LocalDate getLastPaymentDate() {
        return lastPaymentDate;
    }
    public String getMembershipType() {
        return membershipType;
    }


}
