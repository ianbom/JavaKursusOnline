public class Instructor extends User {
    public Instructor(String name, String email, String password) {
        super(name, email, password, "instructor");
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Instructor Info ===");
        System.out.println("Nama  : " + name);
        System.out.println("Email : " + email);
        System.out.println("Role  : " + role);
    }
}
