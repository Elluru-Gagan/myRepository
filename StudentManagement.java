class Student {
    String studentId;
    String studentName;
    String department;

    Student(String studentId, String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
    }
}

class UndergraduateStudent extends Student {
    int semester;
    float cgpa;

    UndergraduateStudent(String studentId, String studentName, String department,
                         int semester, float cgpa) {
        super(studentId, studentName, department);
        this.semester = semester;
        this.cgpa = cgpa;
    }

    void displayUndergraduateDetails() {
        display();
        System.out.println("Semester: " + semester);
        System.out.println("CGPA: " + cgpa);
    }
}

class PostgraduateStudent extends Student {
    String specialization;
    String researchTopic;

    PostgraduateStudent(String studentId, String studentName, String department,
                        String specialization, String researchTopic) {
        super(studentId, studentName, department);
        this.specialization = specialization;
        this.researchTopic = researchTopic;
    }

    void displayPostgraduateDetails() {
        display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Research Topic: " + researchTopic);
    }
}

public class StudentManagement {
    public static void main(String[] args) {

        UndergraduateStudent ug = new UndergraduateStudent(
                "2511021060778",
                "Gagan",
                "CSE",
                3,
                8.8f
        );

        PostgraduateStudent pg = new PostgraduateStudent(
                "2511021060123",
                "PSJ Sai Charan",
                "Computer Science",
                "Artificial Intelligence data structures",
                "AIDS"
        );

        System.out.println("----- Undergraduate Student -----");
        ug.displayUndergraduateDetails();

        System.out.println();

        System.out.println("----- Postgraduate Student -----");
        pg.displayPostgraduateDetails();
    }
}