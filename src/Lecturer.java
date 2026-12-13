import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy, Institute institute, Course course) {
        super(ssNo, name, email, fieldOfStudy, institute);
        teach(course);
    }

    public void teach(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addLecturer(this);
        }
    }

    @Override
    public String getInfo() {
        StringBuilder s = new StringBuilder("преподаватель " + super.getInfo() + " курсы:");
        for (Course c : courses) s.append(" ").append(c.getName()).append(";");
        return s.toString();
    }
}
