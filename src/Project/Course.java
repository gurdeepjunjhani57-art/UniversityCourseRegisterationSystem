package Project;

public class Course {

	    int id;
	    String name;
	    int creditHours;
	    String type;
	    String teacher;

	    Course(int id, String name, int creditHours,  String type, String teacher) {
	        this.id = id;
	        this.name = name;
	        this.creditHours = creditHours;
	        this.type= type;
	        this.teacher = teacher;
	    }
	}