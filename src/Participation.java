public class Participation {
    private final ResearchAssociate researcher;
    private final Project project;
    private final int hours;

    public Participation(ResearchAssociate researcher, Project project, int hours) {
        this.researcher = researcher;
        this.project = project;
        this.hours = hours;
    }

    public Project getProject() { return project; }

    public String getInfo() {
        return researcher.getName() + " - " + hours + " ч";
    }
}
