package Project;

public class Fee {

	    public int calculateFee(Course c) {
	        return 0;
	    }
	}

	class StandardCourseFee extends Fee {
	    public int calculateFee(Course c) {
	        return c.creditHours * 5000;
	    }
	}

	class LabCourseFee extends Fee {
	    public int calculateFee(Course c) {
	        return c.creditHours * 7000; 
	    }
	}

	class ProjectCourseFee extends Fee {
	    public int calculateFee(Course c) {
	        return c.creditHours * 9000; 
	    }
	}