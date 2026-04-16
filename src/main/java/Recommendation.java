import java.util.ArrayList;
import java.util.List;

public class Recommendation {
    private String targetAudience;
    private List<Book> books;

    public Recommendation(String targetAudience) {
        this.targetAudience = targetAudience;
        this.books = new ArrayList<>();
    }

    public Recommendation(String targetAudience, List<Book> books) {
        this.targetAudience = targetAudience;
        this.books = books;
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(int index) {
        if (index >= 0 && index < books.size()) {
            books.remove(index);
        } else {
            System.out.println("Invalid book number.");
        }
    }

    // Deep clone method
    public Recommendation clone() {
        List<Book> clonedBooks = new ArrayList<>();

        for (Book book : books) {
            clonedBooks.add(book.clone());
        }

        return new Recommendation(targetAudience, clonedBooks);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Target Audience: ").append(targetAudience).append("\n");
        sb.append("Books:\n");

        if (books.isEmpty()) {
            sb.append("No books in this recommendation.\n");
        } else {
            for (int i = 0; i < books.size(); i++) {
                sb.append((i + 1)).append(". ").append(books.get(i)).append("\n");
            }
        }

        return sb.toString();
    }
}