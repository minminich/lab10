import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    private final String fieldOfStudy;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy, Institute institute) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
        attachTo(institute);
    }

    public void attachTo(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addMember(this);
        }
    }

    public void joinProject(Project project, int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть больше 0");
        }
        for (Participation p : participations) {
            if (p.getProject() == project) {
                throw new IllegalArgumentException("Сотрудник уже участвует в этом проекте");
            }
        }
        Participation p = new Participation(this, project, hours);
        participations.add(p);
        project.addParticipation(p);
    }

    @Override
    public String getInfo() {
        StringBuilder s = new StringBuilder(super.getInfo() + ", область: " + fieldOfStudy + ", кафедры:");
        for (Institute i : institutes) s.append(" ").append(i.getName()).append(";");
        return s.toString();
    }
}
