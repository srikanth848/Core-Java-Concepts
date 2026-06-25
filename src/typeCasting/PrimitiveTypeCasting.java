package typeCasting;

/*
 * converting one data type to another
 * 
 * up-casting/implicit/widening casting ---> converting a smaller data type to a larger one
 ** this happens automatically
 * 
 * down-casting/explicit/narrowing casting --> converting a larger data type to a smaller one
 ** this requires manual conversion
 ** data will be lost
 */

public class PrimitiveTypeCasting {
	
	public static void main(String[] args) {
		
		// up-casting
		
		int i = 8976876;
		long l = i;
		float f = i;
		
		float fnum = 7855765675.90789F;
		double d = fnum;
		
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(fnum);
		System.out.println(d);
		
		// down-casting
		
		// if long number range is within int number range, then data won't be lost
		long numInRange = 4346456L;
		int intNum1 = (int) numInRange;
		System.out.println(intNum1);
		// but if it is out of number range, then we see the discrepancy
		long numOutRange = 27676786424626L;
		int intNum2 = (int) numOutRange;
		System.out.println(intNum2);
		
		
		double doubleNum = 45657.65563485732853;
		float floatNum = (float) doubleNum;
		System.out.println(floatNum);
		
		// lost decimal
		int num = (int) floatNum;
		System.out.println(num);
		
		
		// implicit casting
		int asciiValueOfA = 'A';
		System.out.println("The ASCII value of A is: " + asciiValueOfA);
		
		// explicit casting
		char asciiVlueOf84 = (char) 84;
		System.out.println("The ASCII value of 84 is: " + asciiVlueOf84);
		
	
	}

}
