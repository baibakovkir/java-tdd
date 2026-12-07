import org.junit.jupiter.api.Test;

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
}
