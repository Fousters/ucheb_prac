public class ProjectMember {
    private int idEmployee;
    private int idProject;
    private String roleInProject;
    private String assignedDate;

    public ProjectMember(int idEmployee, int idProject, String roleInProject, String assignedDate) {
        this.idEmployee = idEmployee;
        this.idProject = idProject;
        this.roleInProject = roleInProject;
        this.assignedDate = assignedDate;
    }

    public int getIdEmployee() { return idEmployee; }
    public int getIdProject() { return idProject; }
    public String getRoleInProject() { return roleInProject; }
}

