import java.util.ArrayList;

public class Course {
    private String title;
    private Category category;
    private Instructor instructor;
    private double price;
    private ArrayList<Lesson> lessons = new ArrayList<>();
    private ArrayList<Review> reviews = new ArrayList<>(); 

    public Course(String title, Category category, Instructor instructor, double price) {
        this.title = title;
        this.category = category;
        this.instructor = instructor;
        this.price = price;
    }

    public String getTitle() { return title; }
    public Category getCategory() { return category; }
    public Instructor getInstructor() { return instructor; }
    public double getPrice() { return price; }

    public void addLesson(Lesson lesson) { lessons.add(lesson); }
    public ArrayList<Lesson> getLessons() { return lessons; }

    public void addReview(Review review) { reviews.add(review); }
    public ArrayList<Review> getReviews() { return reviews; }
    public double getAverageRating() {
        if (reviews.isEmpty()) return 0.0;
        int sum = 0;
        for (Review r : reviews) sum += r.getRating();
        return (double) sum / reviews.size();
    }

    public void displayCourse() {
        String ratingInfo = reviews.isEmpty()
                ? "Belum ada rating"
                : String.format("Rating: %.1f/5 (%d review)", getAverageRating(), reviews.size());

        System.out.println("Course: " + title +
            " | Category: " + category.getName() +
            " | Instructor: " + instructor.getName() +
            " | Harga: Rp " + (long)price +
            " | " + ratingInfo);

        if (lessons.isEmpty()) {
            System.out.println("   (Belum ada lesson)");
        } else {
            System.out.println("   Lessons:");
            for (Lesson l : lessons) {
                System.out.println("   - " + l.getTitle());
            }
        }
    }
}
