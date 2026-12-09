public class Student extends Person {
    private String studentId;
    private String programme;
    private double cgpa;

    public Student(String name, String email, String studentId, String programme, double cgpa) {
        super(name, email);
        this.studentId = studentId;
        this.programme = programme;
        setCgpa(cgpa);
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getProgramme() {
        return programme;
    }

    public void setProgramme(String programme) {
        this.programme = programme;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0.0 && cgpa <= 4.0) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA. Must be between 0.0 and 4.0.");
        }
    }

    public String getAcademicStatus() {
        if (cgpa >= 3.50) {
            return "Dean's List";
        } else if (cgpa >= 2.00) {
            return "Good Standing";
        } else {
            return "Probation";
        }
    }

    @Override
    public String getRoleDescription() {
        return "University Student";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("ID    : " + studentId);
        System.out.println("Prog  : " + programme);
        System.out.printf("CGPA  : %.2f (%s)%n", cgpa, getAcademicStatus());
    }
}
