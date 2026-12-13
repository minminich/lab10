import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private final String name;
    private final Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name, Employee dean, String instituteName, String address) {
        this.name = name;
        this.dean = dean;
        addInstitute(instituteName, address);
    }

    public Institute addInstitute(String instituteName, String address) {
        Institute institute = new Institute(instituteName, address);
        institutes.add(institute);
        return institute;
    }

    public Institute findInstitute(String instituteName) {
        for (Institute i : institutes) {
            if (i.getName().equalsIgnoreCase(instituteName)) return i;
        }
        return null;
    }

    public String getName() { return name; }
    public Employee getDean() { return dean; }

    public String getInfo() {
        StringBuilder s = new StringBuilder("Факультет " + name + ", декан: " + dean.getName());
        for (Institute i : institutes) s.append("\n  ").append(i.getInfo());
        return s.toString();
    }
}
