import java.util.ArrayList;
import java.util.List;

public class Course {
    private final int id;
    private final String name;
    private final float hours;  
    private final List<Lecturer> lecturers = new ArrayList<>();

    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void addLecturer(Lecturer lecturer) { lecturers.add(lecturer); }

    public String getInfo() {
        return "Курс " + id + ": " + name + ", " + hours + " ч/нед, преподавателей: " + lecturers.size();
    }
}
