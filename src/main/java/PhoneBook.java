import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {
    private final Map<String, String> numbersByName = new TreeMap<>();

    public int add(String name, String number) {
        numbersByName.put(name, number);
        return numbersByName.size();
    }

    public String findByNumber(String number) {
        return null;
    }
}
