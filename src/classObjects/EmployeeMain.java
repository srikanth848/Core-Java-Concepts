package classObjects;

// Main class

public class EmployeeMain {
	
	// main method
	public static void main(String[] args) {
		
	// Whenever a class is executed, JVM always looks for the main method and starts the execution
	// Objects can be created in main method or in methods of another class.
			
		Employee emp1 = new Employee(); // new Employee() is an object and emp1 is object reference
		emp1.empID = 001;
		emp1.empName = "Srikanth";
		emp1.empDesignation = "Associate";
		emp1.empSalary = 47648.72;
		emp1.displayEmpDetails();
		
		Employee emp2 = new Employee();
		emp2.empID = 002;
		emp2.empName = "Akanksha";
		emp2.empDesignation = "Programmer";
		emp2.empSalary = 19650.00;
		emp2.displayEmpDetails();
			
	}

}
