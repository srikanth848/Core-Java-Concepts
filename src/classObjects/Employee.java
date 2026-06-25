package classObjects;

/*
 * class
 * collection of variables and methods
 * logical entity or blue print
 * will not occupy any space in memory.
 *
 *
 * object
 * an instance of a class or created using class.
 * physical entity
 * will occupy space in memory
 * a class can have multiple objects
 *
 */

public class Employee {
	
	// variables
	int empID;
	String empName;
	String empDesignation;
	double empSalary;
	
	// methods
	// display method
	void displayEmpDetails() {
		System.out.println(empID);
		System.out.println(empName);
		System.out.println(empDesignation);
		System.out.println(empSalary);
	}
	
	// main method
	public static void main(String[] args) {
		
		Employee emp3 = new Employee();
		emp3.empID = 003;
		emp3.empName = "Tiggy";
		emp3.empDesignation = "Trainee";
		emp3.empSalary = 8000.00;
		emp3.displayEmpDetails();
	}

}
