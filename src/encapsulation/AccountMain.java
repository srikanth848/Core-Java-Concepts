package encapsulation;

public class AccountMain {
	
	public static void main(String args[]) {
		
		Account acc = new Account();
		
		acc.setAccNo(656758766);
		acc.setAccHolder("John");
		acc.setBal(3453.87);
		
		System.out.println(acc.getAccHolder());
		System.out.println(acc.getAccNo());
		System.out.println(acc.getBal());
		
	}

}
