public class Student extends User {
    public Student(String name, String email, String password) {
        super(name, email, password, "student");
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Student Info ===");
        System.out.println("Nama  : " + name);
        System.out.println("Email : " + email);
        System.out.println("Role  : " + role);
    }
}
