package module1;

// Student class to store and manage student information
public class Student {
	
	// Declare private variables for studentId, name, grade and isActive
	private String studentId;
	private String name;
	private double grade;
	private boolean isActive;
	
	// Getter methods for each variable
	public String getStudentId() {
		return studentId;
	}
	
	public String getName() {
		return name;
	}
	
	public double getGrade() {
		return grade;
	}

	public boolean getIsActive() {
		return isActive;
	}
	
	// Setter methods for each variable
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	// Validation to ensure it is between 0 and 100
	public void setGrade(double grade) {
		if(grade >= 0 && grade <= 100) {
			this.grade = grade;
		} else {
			System.out.println("Invalid Grade! Grade must be between 0 and 100 (Inclusive)");
		}
   }
	
	public void setIsActive(boolean isActive) {
		this.isActive = isActive;
	}
	
	// Method to display student details
	public void displayStudent() {
		System.out.println(
				" Student Details: " +
		        "\nID: " + this.studentId +
		        "\nName: " + this.name +
		        "\nGrade: " + this.grade +
		        "\nStatus(Active/Inactive): " + (this.isActive? "Active":"Inactive"));
	}
	
	// Method that returns a letter grade based on the numeric grade
	public char letterGrade() {
		
		char letter_Grade = 'G';
		if(this.grade >= 90 && this.grade <= 100)
			letter_Grade = 'A';
		else if(this.grade >= 80 && this.grade <= 89)
			letter_Grade = 'B';
		else if(this.grade >= 70 && this.grade <= 79)
			letter_Grade = 'C';
		else if(this.grade >= 60 && this.grade <= 69)
			letter_Grade = 'D';
		else
			letter_Grade = 'F';
			
		return letter_Grade;
	}
	
	// Method to check if the student is passing (grade >= 60)
	public boolean isPassing() {
		return getGrade() >= 60  ;
		
	}
}
