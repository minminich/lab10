import java.util.ArrayList;
import java.util.List;

public class University {
    private final List<Faculty> faculties = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();

    public void addEmployee(Employee e) {
        if (findEmployee(e.getSsNo()) != null) {
            throw new IllegalArgumentException("Сотрудник с таким соц. кодом уже есть");
        }
        employees.add(e);
    }

    public void addFaculty(String name, int deanSsNo, String instituteName, String address) {
        Employee dean = findEmployee(deanSsNo);
        if (dean == null) throw new IllegalArgumentException("Сотрудник не найден");
        for (Faculty f : faculties) {
            if (f.getDean() == dean) throw new IllegalArgumentException("Этот сотрудник уже декан");
        }
        faculties.add(new Faculty(name, dean, instituteName, address));
    }

    public void addCourse(Course c) {
        if (findCourse(c.getId()) != null) {
            throw new IllegalArgumentException("Курс с таким номером уже есть");
        }
        courses.add(c);
    }

    public void addProject(Project p) { projects.add(p); }

    public Employee findEmployee(int ssNo) {
        for (Employee e : employees) if (e.getSsNo() == ssNo) return e;
        return null;
    }

    public Faculty findFaculty(String name) {
        for (Faculty f : faculties) if (f.getName().equalsIgnoreCase(name)) return f;
        return null;
    }

    public Institute findInstitute(String name) {
        for (Faculty f : faculties) {
            Institute i = f.findInstitute(name);
            if (i != null) return i;
        }
        return null;
    }

    public Course findCourse(int id) {
        for (Course c : courses) if (c.getId() == id) return c;
        return null;
    }

    public Project findProject(String name) {
        for (Project p : projects) if (p.getName().equalsIgnoreCase(name)) return p;
        return null;
    }

    public String getInfo() {
        StringBuilder s = new StringBuilder("Всего сотрудников: " + Employee.getCounter());
        for (Faculty f : faculties) s.append("\n").append(f.getInfo());
        for (Employee e : employees) s.append("\n").append(e.getInfo());
        for (Course c : courses) s.append("\n").append(c.getInfo());
        for (Project p : projects) s.append("\n").append(p.getInfo());
        return s.toString();
    }
}
