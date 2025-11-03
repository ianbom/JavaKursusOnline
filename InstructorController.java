import java.util.Scanner;


public class InstructorController {
    static Scanner sc = new Scanner(System.in);

    public static void menuInstructor(Instructor instructor) {
        int choice;
        do {
            System.out.println("\n=== Menu Instructor ===");
            System.out.println("1. Lihat Course Saya");
            System.out.println("2. Lihat Lesson dari Course Saya");
            System.out.println("0. Logout");
            System.out.print("Pilih: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    boolean found = false;
                    for (Course c : DataStore.courses) {
                        if (c.getInstructor().equals(instructor)) {
                            c.displayCourse();
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Anda belum memiliki course.");
                    break;

                case 2:
                    System.out.println("Pilih Course milik Anda:");
                    int idx = 1;
                    for (Course c : DataStore.courses) {
                        if (c.getInstructor().equals(instructor)) {
                            System.out.println(idx + ". " + c.getTitle());
                            idx++;
                        }
                    }
                    if (idx == 1) {
                        System.out.println("Anda belum memiliki course.");
                        break;
                    }

                    System.out.print("Masukkan pilihan: ");
                    int pilihCourse = sc.nextInt(); sc.nextLine();
                    idx = 1;
                    for (Course c : DataStore.courses) {
                        if (c.getInstructor().equals(instructor)) {
                            if (idx == pilihCourse) {
                                c.displayCourse();
                                break;
                            }
                            idx++;
                        }
                    }
                    break;

                case 0:
                    System.out.println(" Logout berhasil.");
                    return;
            }
        } while (true);
    }
}
