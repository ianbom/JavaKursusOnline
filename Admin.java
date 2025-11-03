public class Admin extends User {
    public Admin(String name, String email, String password) {
        super(name, email, password, "admin");
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Admin Info ===");
        System.out.println("Nama  : " + name);
        System.out.println("Email : " + email);
        System.out.println("Role  : " + role);
    }
    
}
