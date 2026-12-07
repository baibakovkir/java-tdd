import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PhoneBookTest {
    @Test
    void addReturnsNumberOfContacts() {
        PhoneBook phoneBook = new PhoneBook();

        assertEquals(1, phoneBook.add("Анна", "+79000000001"));
        assertEquals(2, phoneBook.add("Борис", "+79000000002"));
    }
}
