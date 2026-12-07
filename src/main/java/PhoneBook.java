import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {
    private final Map<String, String> numbersByName = new TreeMap<>();
    private final Map<String, String> namesByNumber = new HashMap<>();

    public int add(String name, String number) {
        numbersByName.put(name, number);
        namesByNumber.put(number, name);
        return numbersByName.size();
    }

    public String findByNumber(String number) {
        return namesByNumber.get(number);
    }

    public String findByName(String name) {
        return numbersByName.get(name);
    }

    public void printAllNames() {
        numbersByName.keySet().forEach(System.out::println);
    }
}
