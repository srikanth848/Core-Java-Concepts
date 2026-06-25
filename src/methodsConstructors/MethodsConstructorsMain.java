package methodsConstructors;

public class MethodsConstructorsMain {
	
	public static void main(String args[]) {
		
		// Methods
		
		Methods m = new Methods();
		
		m.m1();
		m.Methods();
		
		String m2_returnString = m.m2_string();
		System.out.println(m2_returnString);
		System.out.println(m.m2_int());
		
		m.m3_singlePara("Srikanth");
		m.m3_multiPara(21, 24000.00, 'A', "Tiggy");
		
		System.out.println(m.m4_add(5, 6));
		char grade = m.m4_grade(75);
		System.out.println(grade);
		
		
		// Constructors
		
		Constructors c_default = new Constructors();
		c_default.sum();
		
		Constructors c_defined = new Constructors(100, 200);
		c_defined.sum();
		
	}

}
