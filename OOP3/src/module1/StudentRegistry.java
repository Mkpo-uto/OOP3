package module1;

// StudentRegistry class to test the Student class 
public class StudentRegistry {

	public static void main(String[] args) {
		// Create two instances of the Student class
		Student s1 = new Student();
		Student s2 = new Student();
		
		// Use setter methods to set values for all attributes of first student
		s1.setName("Mkpo-uto Edet");
		s1.setStudentId("S001");
		s1.setGrade(85.5);
		s1.setIsActive(true);
		
		// Set values for second student
		s2.setName("Edima Edet");
		s2.setStudentId("S002");
		s2.setGrade(92.0);
		s2.setIsActive(true);
		
		// Display details of both students
		s1.displayStudent();
		s2.displayStudent();
		
		// Compare grades and print who has the higher grade
		System.out.println("Displaying details of student with higher grade");
		compareGrade(s1, s2);
		
		// Test the letter grade method for both students
		System.out.println("The letter grade for Student " + s1.getName() + " is: " + s1.letterGrade());
		System.out.println("The letter grade for Student " + s2.getName() + " is: " + s2.letterGrade());
		
		
		// Test the passing status method for both students
			System.out.println(s1.getName() + " is " +  (s1.isPassing() ? "passing!" : "NOT passing!"));
		
		
			System.out.println(s2.getName() + " is " + (s2.isPassing() ? "passing!" : "NOT passing!"));
		
		
		s1.setIsActive(false);
		s1.displayStudent();

	}
	
	// Method to compare the grades of two students and print who has the higher grade
	public static void compareGrade(Student s1, Student s2) {
		if (s1.getGrade() > s2.getGrade())
			s1.displayStudent();
		else
			s2.displayStudent();
	}

}
