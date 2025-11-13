import java.time.LocalDate;

public class Member {
    private final String id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;

    public Member(String id, String fullName, Email email, LocalDate registrationDate) {
        if (id == null || fullName == null || email == null || registrationDate == null)
            throw new IllegalArgumentException("Champs obligatoires");
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.registrationDate = registrationDate;
    }

    // Getters...
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public Email getEmail() { return email; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return id.equals(member.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return fullName + " (" + email + ")";
    }
}
