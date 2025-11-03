import java.util.Scanner;


public class MainApp {
    public static void main(String[] args) {

        DataStore.users.add(new Admin("Admin", "admin@gmail.com", "admin123"));
         DataSeeder.seed();

        while (true) {
            System.out.println("\n=== Sistem Kursus Online ===");
            User currentUser = null;

            while (currentUser == null) {
                System.out.println("1. Login");
                System.out.println("2. Registrasi");
                System.out.print("Pilih: ");
                Scanner sc = new Scanner(System.in);
                int pilih = sc.nextInt(); sc.nextLine();

                switch (pilih) {
                    case 1: currentUser = AuthController.login(); break;
                    case 2: AuthController.registrasi(); break;
                    default: System.out.println("Pilihan tidak valid!");
                }
            }

            if (currentUser.getRole().equals("admin")) {
                AdminController.menuAdmin();
            } else if (currentUser.getRole().equals("instructor")) {
                InstructorController.menuInstructor((Instructor) currentUser);
            } else if (currentUser.getRole().equals("student")) {
                StudentController.menuStudent((Student) currentUser);
            }

        }
    }
}
