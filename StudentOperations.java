public interface StudentOperations {
    void addStudent(Student student);
    void viewStudents();
    void searchStudent(int id);
    void updateStudent(int id, String name, int age, double marks);
    void deleteStudent(int id);
}
