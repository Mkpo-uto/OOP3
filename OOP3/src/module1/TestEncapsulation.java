package module1;

// TestEncapsulation class to test the Employee class
public class TestEncapsulation {

	public static void main(String[] args) {
		// Create two instances of the Employee class
		// One using the parameterized constructor and one using default constructor with setters
	try {	
		Employee e1 = new Employee("Mkpo-uto", 35, 7000);
		Employee e2 = new Employee();
		e2.setName("Edima");
		e2.setAge(33);
		e2.setSalary(6500);
		
		e1.displayEmployee();
		e2.displayEmployee();
		
		//e2.setName("");
		//e2.setAge(10);
		//e2.setSalary(-15);
		
		e1.giveRaise(10);
		e2.giveRaise(10);
		
		e1.displayEmployee();
		e2.displayEmployee();
		
		Employee clonedEmployee = (Employee) e1.clone();
		
		e1.setName("Etimbuk");
		e1.setAge(32);
		e1.setSalary(6500);
		
		e1.giveRaise(10);
		
		e1.displayEmployee();
		clonedEmployee.displayEmployee();
		
		System.out.println(compareSalary(e1, e2));
		
	} catch(CloneNotSupportedException cnse) {
		System.out.println("You can't clone this object!");
	} catch(InvalidNameException ine) {
		System.out.println(ine.getMessage());
	} catch(InvalidAgeException iae) {
		System.out.println(iae.getMessage());
	} catch(InvalidSalaryException ise) {
		System.out.println(ise.getMessage());
	}
		

	}
	
	// public static method to compare two salaries
		public static String compareSalary(Employee emp, Employee emp1) {
			String output = "";
			if(emp.getSalary() > emp1.getSalary()) {
				output = emp.getName();
			} else if (emp1.getSalary() > emp.getSalary()) {
				output = emp1.getName();
			} else {
				output = "Equal salaries";
			}
			return output;
		}

}
