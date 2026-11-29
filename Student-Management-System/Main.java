public class Main {

    public static void main(String[] args) {

        // Create StudentDAO object
        StudentDAO dao = new StudentDAO();

        // Create Student objects
        Student s1 = new Student(
            101, "Rahul", 21, "CSE", "rahul@gmail.com"
        );

        Student s2 = new Student(
            102, "Priya", 20, "ECE", "priya@gmail.com"
        );

        Student s3 = new Student(
            103, "Arun", 22, "IT", "arun@gmail.com"
        );

        // Insert students into database
        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);

        // Display all students
        dao.displayStudents();
    }
}