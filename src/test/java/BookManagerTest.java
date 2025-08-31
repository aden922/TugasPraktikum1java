import org.example.Book;
import org.example.BookManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BookManagerTest {
    private BookManager bookManager;

    @BeforeEach
    void setUp() {
        bookManager = new BookManager();
    }

    @Test
    @DisplayName("test menambahkan buku")
    void testAddBook() {
        Book buku = new Book("pemrograman", "andi", 2020);
        bookManager.addBook(buku);
        assertEquals(1, bookManager.getBookCount());
    }


    @Test
    @DisplayName("test menghapus buku yang ada")
    void testRemoveExistingBook2() {
        Book buku = new Book("basis data", "erlangga", 2021);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("basis data");
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang tidak ada")
    void testRemoveNonExistingBook() {
        Book buku = new Book("Algoritma", "Budi", 2019);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("Matematika");
        assertFalse(removed);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test mencari buku by author")
    void testFindBookByAuthor() {
        Book buku1 = new Book("Jaringan", "Citra", 2021);
        Book buku2 = new Book("AI", "Citra", 2000);
        bookManager.addBook(buku1);
        bookManager.addBook(buku2);

        List<Book> hasil = bookManager.findBooksByAuthor("Citra");
        assertEquals(2, hasil.size());
    }

    @Test
    @DisplayName("Test mendapatkan semua buku")
    void testGetAllBooks() {
        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        Book buku2 = new Book("Database", "Budi", 2001);

        bookManager.addBook(buku1);
        bookManager.addBook(buku2);

        List<Book> semuaBuku = bookManager.getAllBuku();
        assertEquals(2, semuaBuku.size());
    }
    @Test
    @DisplayName("Test mencari buku berdasarkan tahun")
    void testFindBookByYear() {
        Book buku1 = new Book("Jaringan", "Citra", 2021);
        Book buku2 = new Book("AI", "Citra", 2022);
        bookManager.addBook(buku1);
        bookManager.addBook(buku2);

        List<Book> hasil = bookManager.findBooksByYear(2021);
        assertEquals(1, hasil.size());
        assertEquals("Jaringan", hasil.get(0).getJudul_buku());
    }

    @Test
    @DisplayName("Test mencari buku berdasarkan tahun yang tidak ada")
    void testFindBookByYearNotFound() {
        Book buku1 = new Book("Jaringan", "Citra", 2021);
        bookManager.addBook(buku1);

        List<Book> hasil = bookManager.findBooksByYear(2025);
        assertTrue(hasil.isEmpty());
    }

    @Test
    @DisplayName("Test mendapatkan jumlah buku")
    void testGetBookCount() {
        assertEquals(0, bookManager.getBookCount());

        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku1);
        assertEquals(1, bookManager.getBookCount());

        Book buku2 = new Book("Database", "Budi", 2001);
        bookManager.addBook(buku2);
        assertEquals(2, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test containsBook")
    void testContainsBook() {
        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku1);

        assertTrue(bookManager.containsBook("Pemrograman"));
        assertFalse(bookManager.containsBook("Jaringan"));
    }

    @Test
    @DisplayName("Test clearAllBooks")
    void testClearAllBooks() {
        Book buku1 = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku1);

        bookManager.clearAllBooks();
        assertEquals(0, bookManager.getBookCount());
    }
    @Test
    @DisplayName("test menambahkan buku error")
    void testAddBook2() {
        Book buku = new Book("pemrograman", "andi", 1905);
        bookManager.addBook(buku);
        assertEquals(1, bookManager.getBookCount());
    }


}
