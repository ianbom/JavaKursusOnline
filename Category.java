
import java.util.ArrayList;

public class Category {
    private String name;
    private ArrayList<Course> courses = new ArrayList<>();

    public Category(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void displayCategory() {
        System.out.println("Category: " + name);
        if (courses.isEmpty()) {
            System.out.println("  (Belum ada course)");
        } else {
            System.out.println("  Courses:");
            for (Course c : courses) {
                System.out.println("   - " + c.getTitle());
            }
        }
    }
}
