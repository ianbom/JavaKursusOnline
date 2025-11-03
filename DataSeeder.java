public class DataSeeder {
    public static void seed() {
        Category programming = new Category("Programming");
        Category design = new Category("Design");
        DataStore.categories.add(programming);
        DataStore.categories.add(design);

        Instructor ins1 = new Instructor("Budi", "budi@edu.com", "budi123");
        Instructor ins2 = new Instructor("Siti", "siti@edu.com", "siti123");
        DataStore.users.add(ins1);
        DataStore.users.add(ins2);

        Course javaOop = new Course("Java OOP", programming, ins1, 250000);
        Course uiux = new Course("UI/UX Design Basics", design, ins2, 200000);

        javaOop.addLesson(new Lesson("Encapsulation", "Belajar konsep enkapsulasi di Java."));
        javaOop.addLesson(new Lesson("Inheritance", "Belajar konsep pewarisan di Java."));
        uiux.addLesson(new Lesson("Intro to UI/UX", "Pengantar UI/UX untuk pemula."));
        uiux.addLesson(new Lesson("Design Thinking", "Tahapan design thinking dalam UI/UX."));

        programming.addCourse(javaOop);
        design.addCourse(uiux);
        DataStore.courses.add(javaOop);
        DataStore.courses.add(uiux);

        System.out.println("Sample data berhasil dimuat.");
    }
}
