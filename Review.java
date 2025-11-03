public class Review {
    private Student student;
    private Course course;
    private int rating;       
    private String comment;

    public Review(Student student, Course course, int rating, String comment) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating harus 1-5");
        }
        this.student = student;
        this.course = course;
        this.rating = rating;
        this.comment = comment;
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }

    public void display() {
        System.out.println("- " + student.getName() + " memberi rating " + rating + "/5");
        System.out.println("  Komentar: " + comment);
    }
}
