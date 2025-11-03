import java.util.ArrayList;
import java.util.Scanner;

public class AdminController {
    private static final Scanner sc = new Scanner(System.in);

    public static void menuAdmin() {
        while (true) {
            printMenu();
            int choice = readInt("Pilih: ");

            switch (choice) {
                case 1 -> handleCreateCategory();
                case 2 -> handleCreateCourse();
                case 3 -> handleCreateLesson();
                case 4 -> handleListCategories();
                case 5 -> handleListCourses();
                case 6 -> handleCreateInstructor();
                case 7 -> handleShowInstructors();
                case 0 -> {
                    System.out.println("Logout berhasil.");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Menu Admin ===");
        System.out.println("1. Buat Category Baru");
        System.out.println("2. Buat Course Baru");
        System.out.println("3. Buat Lesson Baru");
        System.out.println("4. Lihat Semua Category");
        System.out.println("5. Lihat Semua Course");
        System.out.println("6. Buat Instructor Baru");
        System.out.println("7. Lihat Semua Instructor");
        System.out.println("0. Logout");
    }

    

    private static void handleCreateCategory() {
        String name = readLine("Nama Category: ");
        if (name.isBlank()) { System.out.println("Nama tidak boleh kosong."); return; }

        Category cat = new Category(name);
        DataStore.categories.add(cat);
        System.out.println(" Category berhasil dibuat!");
    }

    private static void handleCreateCourse() {
        if (DataStore.categories.isEmpty()) {
            System.out.println(" Tambahkan category dulu!");
            return;
        }
        String title = readLine("Judul Course: ");
        if (title.isBlank()) { System.out.println("Judul tidak boleh kosong."); return; }

        Category category = chooseCategory();
        if (category == null) return;

        Instructor instructor = chooseInstructor();
        if (instructor == null) return;

        double price = readDouble("Harga Course (Rp): ");
        Course course = new Course(title, category, instructor, price);

        category.addCourse(course);
        DataStore.courses.add(course);
        System.out.println(" Course berhasil dibuat!");
    }

    private static void handleCreateLesson() {
        if (DataStore.courses.isEmpty()) {
            System.out.println(" Tambahkan course dulu!");
            return;
        }
        Course course = chooseCourse();
        if (course == null) return;

        String title = readLine("Judul Lesson: ");
        String content = readLine("Isi Lesson: ");
        if (title.isBlank() || content.isBlank()) {
            System.out.println("Judul/Konten tidak boleh kosong.");
            return;
        }

        course.addLesson(new Lesson(title, content));
        System.out.println(" Lesson berhasil dibuat!");
    }

    private static void handleListCategories() {
        if (DataStore.categories.isEmpty()) {
            System.out.println("(Belum ada category)");
            return;
        }
        for (Category c : DataStore.categories) c.displayCategory();
    }

    private static void handleListCourses() {
        if (DataStore.courses.isEmpty()) {
            System.out.println("(Belum ada course)");
            return;
        }
        for (Course c : DataStore.courses) c.displayCourse();
    }

    private static void handleCreateInstructor() {
        System.out.println("\n=== Buat Instructor Baru ===");
        String name = readLine("Nama Instructor: ");
        String email = readLine("Email Instructor: ");
        String password = readLine("Password: ");

        if (name.isBlank() || email.isBlank() || password.isBlank()) {
            System.out.println("Nama/Email/Password tidak boleh kosong.");
            return;
        }

        Instructor newInstructor = new Instructor(name, email, password);
        DataStore.users.add(newInstructor);
        System.out.println(" Instructor berhasil dibuat: " + newInstructor.getName());
    }

    private static void handleShowInstructors() {
        System.out.println("\n=== Daftar Instructor ===");
        boolean found = false;
        for (User u : DataStore.users) {
            if (u instanceof Instructor ins) {
                System.out.println("- " + ins.getName() + " (" + ins.getEmail() + ")");
                found = true;
            }
        }
        if (!found) System.out.println("(Belum ada instructor)");
    }

    // ====== PICKERS ======
    private static Category chooseCategory() {
        System.out.println("\nPilih Category:");
        for (int i = 0; i < DataStore.categories.size(); i++) {
            System.out.println((i + 1) + ". " + DataStore.categories.get(i).getName());
        }
        int idx = readInt("Masukkan nomor category (0 untuk batal): ");
        if (idx == 0) { System.out.println("Dibatalkan."); return null; }
        if (idx < 1 || idx > DataStore.categories.size()) {
            System.out.println("Pilihan category tidak valid!");
            return null;
        }
        return DataStore.categories.get(idx - 1);
    }

    private static Instructor chooseInstructor() {
        ArrayList<Instructor> instructorList = new ArrayList<>();
        for (User u : DataStore.users) if (u instanceof Instructor) instructorList.add((Instructor) u);

        if (instructorList.isEmpty()) {
            System.out.println(" Tidak ada instructor. Tambahkan dulu!");
            return null;
        }

        System.out.println("\nPilih Instructor:");
        for (int i = 0; i < instructorList.size(); i++) {
            System.out.println((i + 1) + ". " + instructorList.get(i).getName() +
                               " (" + instructorList.get(i).getEmail() + ")");
        }
        int idx = readInt("Masukkan nomor instructor (0 untuk batal): ");
        if (idx == 0) { System.out.println("Dibatalkan."); return null; }
        if (idx < 1 || idx > instructorList.size()) {
            System.out.println("Pilihan instructor tidak valid!");
            return null;
        }
        return instructorList.get(idx - 1);
    }

    private static Course chooseCourse() {
        System.out.println("\nPilih Course:");
        for (int i = 0; i < DataStore.courses.size(); i++) {
            System.out.println((i + 1) + ". " + DataStore.courses.get(i).getTitle());
        }
        int idx = readInt("Masukkan nomor course (0 untuk batal): ");
        if (idx == 0) { System.out.println("Dibatalkan."); return null; }
        if (idx < 1 || idx > DataStore.courses.size()) {
            System.out.println("Pilihan course tidak valid!");
            return null;
        }
        return DataStore.courses.get(idx - 1);
    }

    private static String readLine(String label) {
        System.out.print(label);
        return sc.nextLine();
    }

    private static int readInt(String label) {
        while (true) {
            int val = 0;
            try {
                System.out.print(label);
                String input = sc.nextLine().trim();
                val = Integer.parseInt(input);
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            } finally {
                System.out.println("Mencoba memproses input: " + val);
            }
        }
    }

    private static double readDouble(String label) {
        while (true) {
            try {
                System.out.print(label);
                double val = Double.parseDouble(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka/desimal yang valid.");
            }
        }
    }
}
