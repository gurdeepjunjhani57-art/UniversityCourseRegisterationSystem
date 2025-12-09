package Project;

public class Student {
	
	    int id;
	    String name;
	    Course[] registered = new Course[10];
	    int count = 0;

	    Student(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }

	    void registerCourse(Course c) {
	        registered[count] = c;
	        count++;
	        System.out.println("Course Registered: " + c.name);
	    }

	    void showCourses() {
	        System.out.println("\nRegistered Courses of " + name + ":");
	        for (int i = 0; i < count; i++) {
	            System.out.println((i + 1) + ". " + registered[i].name + " (" + registered[i].type + ")");
	        } 
            }
}