

import java.util.Scanner;


public class AuthController {
    static Scanner sc = new Scanner(System.in);

    public static User login() {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        for (User u : DataStore.users) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                System.out.println(" Login berhasil! Selamat datang, " + u.getName());
                return u;
            }
        }
        System.out.println(" Login gagal!");
        return null;
    }

    public static void registrasi() {
        System.out.print("Masukkan nama: ");
        String name = sc.nextLine();
        System.out.print("Masukkan email: ");
        String email = sc.nextLine();
        System.out.print("Masukkan password: ");
        String password = sc.nextLine();

        System.out.println("Pilih role: 1. Admin | 2. Instructor | 3. Student");
        int r = sc.nextInt(); sc.nextLine();
        User newUser = null;
        switch (r) {
            case 1: newUser = new Admin(name, email, password); break;
            case 2: newUser = new Instructor(name, email, password); break;
            case 3: newUser = new Student(name, email, password); break;
            default:
                System.out.println("Role tidak valid!");
                return;
        }
        DataStore.users.add(newUser);
        System.out.println(" Registrasi berhasil!");
    }
}
