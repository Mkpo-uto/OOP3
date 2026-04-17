package module1;

class InvalidNameException extends Exception {
	public InvalidNameException(String message) {
		super(message);
	}
}

class InvalidAgeException extends Exception {
	public InvalidAgeException(String message) {
		super(message);
	}
}

class InvalidSalaryException extends Exception {
	public InvalidSalaryException(String message) {
		super(message);
	}
}

public class Employee implements Cloneable {

	//private members
	private String name;
	private int age;
	private double salary;
	
	// Default Constructor
	public Employee() {
		name = "Unknown";
		age = 18;
		salary = 0.0;
	}
	
	// Overloaded Constructor
	public Employee(String name, int age, double salary) throws InvalidNameException, InvalidAgeException, InvalidSalaryException {
		setName(name);
		setAge(age);
		setSalary(salary);
	}
	
	// Getters and Setters
	// Add validation logic in the setter methods
	public String getName() {
		return name;
	}
	
	// For name: Ensure it is not null or empty
	public void setName(String name) throws InvalidNameException{
		if((name.equals(null)) || (name.equals("")) ) {
			throw new InvalidNameException("Invalid name! Enter a valid name:");
		}
		this.name = name;
	}
	
	public int getAge() {
		return age;
	}
	
	// For age: Ensure it is between 18 and 65 (inclusive)
	public void setAge(int age) throws InvalidAgeException{
		if((age < 18) || (age > 65)) {
			throw new InvalidAgeException("Invalid age! Age must be between 18 and 65 (inclusive)");
		}
		this.age = age;
	}
	
	public double getSalary() {
		return salary;
	}
	
	// For salary: Ensure it is greater than or equal to 0
	public void setSalary(double salary) throws InvalidSalaryException{
		if(salary < 0) {
			throw new InvalidSalaryException("Invalid salary! Salary must be greater than or equal to 0!");
		}
		this.salary = salary;
	}
	
	// public method to calculate annual salary
	public double calculateAnnualSalary() {
		return this.salary * 12;
	}
	
	// public method to give a raise (percentage)
	public void giveRaise(double percentage) {
		if(percentage > 0) {
		double raise = ((percentage / 100) * salary);
		salary += raise;
		} else {
			System.out.println("Percentage must be positive!");
		}
	}
	
	// public method to display employee details
	public void displayEmployee() {
		System.out.println(
				"--- Employee Details ---"
				+ " Name: " + this.name 
				+ " Age: " + this.age 
				+ " Monthly Salary: " + this.salary 
				+ " Annual Salary: " + calculateAnnualSalary());
	}
	
	// Override the clone method to make Employee objects cloneable
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	
}
