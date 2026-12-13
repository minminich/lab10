import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private final String name;
    private final LocalDate start;
    private final LocalDate end;
    private final List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("Дата окончания раньше даты начала");
        }
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() { return name; }
    public void addParticipation(Participation p) { participations.add(p); }

    public String getInfo() {
        StringBuilder s = new StringBuilder("Проект " + name + " (" + start + " - " + end + "):");
        for (Participation p : participations) s.append(" ").append(p.getInfo()).append(";");
        return s.toString();
    }
}
