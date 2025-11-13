import java.util.*;

public class Library {
    private final Set<Book> books = new HashSet<>();
    private final Set<Member> members = new HashSet<>();
    private final Set<Loan> loans = new HashSet<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void loanBook(Book book, Member member, Loan loan) {
        loans.add(loan);
    }

    public Set<Book> getBooks() {
        return Collections.unmodifiableSet(books);
    }

    public Set<Member> getMembers() {
        return Collections.unmodifiableSet(members);
    }

    public Set<Loan> getLoans() {
        return Collections.unmodifiableSet(loans);
    }
}
