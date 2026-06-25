package methodsConstructors;

public class Test {
	
	int num = 20;
	
	int m1(int x) {
		return x *= 100;
	}
	
	int m2(Test t) {
		return t.num = 99;
	}

}
