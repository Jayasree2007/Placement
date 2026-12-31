public class account {
	private int accountno;
	private String holdername;
	private double balance;
	
	
	
	account(int accountno, String holdername,double balance){
		this.accountno = accountno;
		this.holdername = holdername;
		this.balance = balance;
		
	}
	///getter method
	public double getBalance() {
		return balance;
	}
	public String getHoldername() {
		return holdername;
	}
	
	//setter method
	public void setBalance(double balance) {
		this.balance = balance;
		
	}
	
	
	void display(){
		System.out.println("account no:" +accountno);
		System.out.println("account holdername:" +holdername);
		System.out.println("balance:" +balance);
		
	}
	
	

}
------------------------------------------------
package placement.java;

public class bank {
	public static void main(String [] args) {
		
		
		account a = new account(1021,"jaya",10000);
		account a1 = new account(1721,"sree",1000);
		
		a.display();
		a1.display();
		
		
		
		System.out.println(a.getBalance());
		System.out.println(a1.getHoldername());
		a.setBalance(50000.0);
		a.display();
		
	}
	

}