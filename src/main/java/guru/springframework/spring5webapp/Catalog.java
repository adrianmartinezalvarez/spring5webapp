package guru.springframework.spring5webapp;

import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
class Catalog {
    public record Book(String title, String author, int year) {}

    private static final List<Book> BOOKS = List.of(
            new Book("Pride and Prejudice", "Jane Austen", 1813),
            new Book("Frankenstein", "Mary Shelley", 1818),
            new Book("Persuasion", "Jane Austen", 1818),
            new Book("Jane Eyre", "Charlotte Brontë", 1847),
            new Book("Little Women", "Louisa May Alcott", 1868),
            new Book("The Time Machine", "H. G. Wells", 1895));

    List<Book> search(String query) {
        if (query.length() > 80) {
            throw new IllegalArgumentException("Use up to 80 characters.");
        }
        String term = query.strip().toLowerCase(Locale.ROOT);
        return BOOKS.stream()
                .filter(book -> book.title().toLowerCase(Locale.ROOT).contains(term)
                        || book.author().toLowerCase(Locale.ROOT).contains(term))
                .toList();
    }
}
