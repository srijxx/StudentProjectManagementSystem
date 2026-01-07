public class Project {
    String studentName;
    String title;
    String domain;
    String guide;
    String teamMembers;
    String description;
    int progress;

    public Project(String studentName, String title, String domain,
                   String guide, String teamMembers,
                   String description, int progress) {
        this.studentName = studentName;
        this.title = title;
        this.domain = domain;
        this.guide = guide;
        this.teamMembers = teamMembers;
        this.description = description;
        this.progress = progress;
    }
}
