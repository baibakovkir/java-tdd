import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PhoneBookTest {
    @Test
    void addReturnsNumberOfContacts() {
        PhoneBook phoneBook = new PhoneBook();

        assertEquals(1, phoneBook.add("Анна", "+79000000001"));
        assertEquals(2, phoneBook.add("Борис", "+79000000002"));
    }

    @Test
    void findByNumberReturnsMatchingName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Анна", "+79000000001");
        phoneBook.add("Борис", "+79000000002");

        assertEquals("Борис", phoneBook.findByNumber("+79000000002"));
        assertEquals("Анна", phoneBook.findByNumber("+79000000001"));
    }

    @Test
    void findByNumberReturnsNullForUnknownNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Анна", "+79000000001");

        assertNull(phoneBook.findByNumber("+79000000002"));
    }

    @Test
    void findByNameReturnsMatchingNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Анна", "+79000000001");
        phoneBook.add("Борис", "+79000000002");

        assertEquals("+79000000002", phoneBook.findByName("Борис"));
        assertEquals("+79000000001", phoneBook.findByName("Анна"));
    }

    @Test
    void findByNameReturnsNullForUnknownName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Анна", "+79000000001");

        assertNull(phoneBook.findByName("Борис"));
    }

    @Test
    void printAllNamesPrintsNamesInAlphabeticalOrder() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Вера", "+79000000003");
        phoneBook.add("Анна", "+79000000001");
        phoneBook.add("Борис", "+79000000002");

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOut);
            phoneBook.printAllNames();
        } finally {
            System.setOut(originalOut);
        }

        String newline = System.lineSeparator();
        assertEquals("Анна" + newline + "Борис" + newline + "Вера" + newline,
                output.toString(StandardCharsets.UTF_8));
    }
}
