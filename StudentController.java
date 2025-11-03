import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentController {
    private static final Scanner sc = new Scanner(System.in);

    public static void menuStudent(Student student) {
        while (true) {
            printMenu();
            int choice = readInt("Pilih: ");
            switch (choice) {
                case 1 -> handleListAllCourses();
                case 2 -> handleEnroll(student);
                case 3 -> handleListMyEnrollments(student);
                case 4 -> handlePayEnrollment(student);
                case 5 -> handleReview(student);
                case 0 -> {
                    System.out.println("Logout berhasil.");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Menu Student ===");
        System.out.println("1. Lihat Semua Course");
        System.out.println("2. Daftar (Enroll) Course");
        System.out.println("3. Lihat Enrollments Saya");
        System.out.println("4. Bayar Enrollment");
        System.out.println("5. Beri Review (hanya course lunas)");
        System.out.println("0. Logout");
    }

    private static void handleListAllCourses() {
        if (DataStore.courses.isEmpty()) {
            System.out.println("(Belum ada course)");
            return;
        }
        for (Course c : DataStore.courses) c.displayCourse();
    }

    private static void handleEnroll(Student student) {
        if (DataStore.courses.isEmpty()) {
            System.out.println("Belum ada course.");
            return;
        }

        Course chosen = chooseCourse();
        if (chosen == null) return;

        if (hasEnrollment(student, chosen)) {
            System.out.println("Kamu sudah terdaftar di course ini.");
            return;
        }

        DataStore.enrollments.add(new Enrollment(student, chosen));
        System.out.println(" Enroll berhasil. Status: Belum bayar. Harga: Rp " + (long) chosen.getPrice());
    }

    private static void handleListMyEnrollments(Student student) {
        List<Enrollment> mine = getStudentEnrollments(student);
        if (mine.isEmpty()) {
            System.out.println("(Belum ada enrollment)");
            return;
        }
        System.out.println("\n=== Enrollments Saya ===");
        for (Enrollment e : mine) e.display();
    }

    private static void handlePayEnrollment(Student student) {
        List<Enrollment> mine = getStudentEnrollments(student);
        if (mine.isEmpty()) {
            System.out.println("(Belum ada enrollment)");
            return;
        }

        Enrollment target = chooseEnrollment(mine, "Pilih enrollment yang ingin dibayar:");
        if (target == null) return;

        if (target.isPaid()) {
            System.out.println("Enrollment ini sudah lunas.");
            return;
        }

        double pay = readDouble("Masukkan nominal pembayaran (Rp): ");
        try {
            target.pay(pay);
            System.out.println(" Pembayaran berhasil. Status sekarang: Lunas.");
        } catch (Exception ex) {
            System.out.println(" Gagal bayar: " + ex.getMessage());
        }
    }

    private static void handleReview(Student student) {
        List<Enrollment> paid = getStudentPaidEnrollments(student);
        if (paid.isEmpty()) {
            System.out.println("Tidak ada course lunas untuk direview.");
            return;
        }

        Enrollment target = chooseEnrollment(paid, "Pilih course yang ingin direview:");
        if (target == null) return;

        Course course = target.getCourse();

        if (hasReviewed(student, course)) {
            System.out.println("Kamu sudah memberi review untuk course ini.");
            waitEnter();
            return;
        }

        int rating = readInt("Rating (1-5): ");
        if (rating < 1 || rating > 5) {
            System.out.println("Rating harus 1-5");
            return;
        }
        String comment = readLine("Komentar: ");

        Review review = new Review(student, course, rating, comment);
        DataStore.reviews.add(review);
        course.addReview(review);
        System.out.println(" Review tersimpan. Terima kasih!");
    }

    private static Course chooseCourse() {
        System.out.println("\nPilih Course:");
        for (int i = 0; i < DataStore.courses.size(); i++) {
            Course c = DataStore.courses.get(i);
            System.out.println((i + 1) + ". " + c.getTitle() + " (Rp " + (long) c.getPrice() + ")");
        }
        int idx = readInt("Masukkan nomor course (0 untuk batal): ");
        if (idx == 0) { System.out.println("Dibatalkan."); return null; }
        if (idx < 1 || idx > DataStore.courses.size()) {
            System.out.println("Pilihan tidak valid!");
            return null;
        }
        return DataStore.courses.get(idx - 1);
    }

    private static Enrollment chooseEnrollment(List<Enrollment> list, String title) {
        System.out.println("\n" + title);
        for (int i = 0; i < list.size(); i++) {
            Enrollment e = list.get(i);
            System.out.println((i + 1) + ". " + e.getCourse().getTitle() +
                    " | Harga: Rp " + (long) e.getCourse().getPrice() +
                    " | Status: " + (e.isPaid() ? "Lunas" : "Belum"));
        }
        int pick = readInt("Masukkan nomor (0 untuk batal): ");
        if (pick == 0) { System.out.println("Dibatalkan."); return null; }
        if (pick < 1 || pick > list.size()) {
            System.out.println("Pilihan tidak valid!");
            return null;
        }
        return list.get(pick - 1);
    }

    private static List<Enrollment> getStudentEnrollments(Student s) {
        List<Enrollment> mine = new ArrayList<>();
        for (Enrollment e : DataStore.enrollments) {
            if (e.getStudent().equals(s)) mine.add(e);
        }
        return mine;
    }

    private static List<Enrollment> getStudentPaidEnrollments(Student s) {
        List<Enrollment> paid = new ArrayList<>();
        for (Enrollment e : DataStore.enrollments) {
            if (e.getStudent().equals(s) && e.isPaid()) paid.add(e);
        }
        return paid;
    }

    private static boolean hasEnrollment(Student s, Course c) {
        for (Enrollment e : DataStore.enrollments) {
            if (e.getStudent().equals(s) && e.getCourse().equals(c)) return true;
        }
        return false;
    }

    private static boolean hasReviewed(Student s, Course c) {
        for (Review r : DataStore.reviews) {
            if (r.getStudent().equals(s) && r.getCourse().equals(c)) return true;
        }
        return false;
    }

    private static void waitEnter() {
        System.out.println("(Tekan Enter untuk kembali)");
        sc.nextLine();
    }


    private static String readLine(String label) {
        System.out.print(label);
        return sc.nextLine();
    }

    private static int readInt(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private static double readDouble(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka/desimal yang valid.");
            }
        }
    }
}
