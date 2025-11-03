public class Enrollment {
    private Student student;
    private Course course;
    private boolean paid;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.paid = false;
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public boolean isPaid() { return paid; }

    public void pay(double amount) throws Exception {
        if (amount < course.getPrice()) {
            throw new Exception("Jumlah pembayaran kurang. Harga kursus: Rp " + (long)course.getPrice());
        }
        this.paid = true;
    }

    public void display() {
        System.out.println("- " + course.getTitle() + " | Harga: Rp " + (long)course.getPrice()
                + " | Status: " + (paid ? "Lunas" : "Belum bayar"));
    }
}
