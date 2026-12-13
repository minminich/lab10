import java.util.ArrayList;
import java.util.List;

public class Institute {
    private final String name;
    private final String address;
    private final List<ResearchAssociate> members = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public void addMember(ResearchAssociate r) { members.add(r); }

    public String getInfo() {
        return "Кафедра " + name + ", адрес: " + address + ", научных сотрудников: " + members.size();
    }
}
