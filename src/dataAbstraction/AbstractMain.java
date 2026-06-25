package dataAbstraction;

public class AbstractMain {
	
	public static void main(String[] args) {
		
		AbstractClass ac = new AC();
		System.out.println(ac.x);
		ac.x = 20;
		System.out.println(ac.x);
		ac.m1();
		ac.m2();
		
		AC ac1 = new AC();
		System.out.println(ac1.x);
		ac1.x = 40;
		System.out.println(ac1.x);
		ac1.m1();
		ac1.m2();
		ac1.m3();
		
	}

}
