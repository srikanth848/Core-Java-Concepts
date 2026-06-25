package encapsulation;

/*
 * Encapsulation is wrapping variables and methods into single unit (class)
 * 
 * achieved by making variables private
 * these private variables are operated/accessed through getters and setters only
 * 
 */

public class Account {
	
	private int accNo;
	private String accHolder;
	private double bal;
	
	public int getAccNo() {
		return accNo;
	}
	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}
	public String getAccHolder() {
		return accHolder;
	}
	public void setAccHolder(String accHolder) {
		this.accHolder = accHolder;
	}
	public double getBal() {
		return bal;
	}
	public void setBal(double bal) {
		this.bal = bal;
	}
	

}
