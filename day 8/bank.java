package placement.java;

public class account {
	private int accountno;
	private String holdername;
	private String accounttype;
	private int balance;
	
	account(){
		accountno = 0;
		holdername = "unknown";
		accounttype ="nil";
		balance = 0;
		
	}
	account(int accountno, String holdername,String accounttype,int balance){
		this.accountno = accountno;
		this.holdername = holdername;
		this.accounttype = accounttype;
		this.balance = balance;
		
	}
	
	void display(){
		System.out.println("account no:" +accountno);
		System.out.println("account holdername:" +holdername);
		System.out.println("account type:" +accounttype);
		System.out.println("balance:" +balance);
		
	}
	
	

}
-------------------------------------------------------------
package placement.java;

public class bank {
	public static void main(String [] args) {
		
		account b1 = new account();
		account a = new account(1021,"jaya","savings",10000);
		account a1 = new account(1721,"sree","savings",1000);
		b1.display();
		a.display();
		a1.display();
		
		// array of object;
		account[] s = new account[3];
		int curr =0;
		s[curr++] = new account(1024,"arun","current",1000);
		s[curr++] = new account(1026,"roja","savings",10000);
		s[curr++] = new account(1027,"jasmine","current",100000);
		for(int i=0; i<s.length;i++) {
			s[i].display();
			
		}
		
		
	}
	

}
