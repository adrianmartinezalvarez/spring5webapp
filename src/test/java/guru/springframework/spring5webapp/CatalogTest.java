package guru.springframework.spring5webapp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CatalogTest {
    private final Catalog service = new Catalog();

    @Test
    void findsMatchesByAuthorOrTitle() {
        assertEquals(2, service.search("  AUSTEN  ").size());
        assertEquals("Mary Shelley", service.search("frank").getFirst().author());
        assertEquals(1, service.search("BRONTË").size());
    }

    @Test
    void distinguishesEmptyResultsFromAnEmptyQuery() {
        assertEquals(0, service.search("unlisted").size());
        assertEquals(6, service.search(" ").size());
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> service.search("a".repeat(81)));
    }
}
