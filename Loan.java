import java.time.LocalDate;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null || member == null || loanDate == null || dueDate == null)
            throw new IllegalArgumentException("Champs obligatoires (book, member, dates)");
        if (dueDate.isBefore(loanDate))
            throw new IllegalArgumentException("Date d’échéance invalide (avant la date d’emprunt)");

        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ONGOING;
    }

    public void markReturned() {
        if (status.canTransitionTo(LoanStatus.RETURNED)) {
            status = LoanStatus.RETURNED;
        } else {
            throw new IllegalStateException("Transition de statut invalide");
        }
    }

    public void updateStatus(LocalDate today) {
        if (today == null)
            throw new IllegalArgumentException("Date actuelle invalide");
        if (status == LoanStatus.ONGOING && today.isAfter(dueDate)) {
            status = LoanStatus.LATE;
        }
    }

    public boolean isLate() {
        return status == LoanStatus.LATE;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "book=" + book +
                ", member=" + member +
                ", loanDate=" + loanDate +
                ", dueDate=" + dueDate +
                ", status=" + status +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan)) return false;
        Loan loan = (Loan) o;
        return book.equals(loan.book) &&
                member.equals(loan.member) &&
                loanDate.equals(loan.loanDate);
    }

    @Override
    public int hashCode() {
        return book.hashCode() + member.hashCode() + loanDate.hashCode();
    }
}
