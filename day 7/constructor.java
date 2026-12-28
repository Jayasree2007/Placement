import java.util.Arrays;


public class demo {
	String name;
	int rollNo;
	int age;
	String department;
	int[] marks;
	
	// non parameterized constructor
	demo(){
		this.name = "jaya";
		this.rollNo = 101;
		this.age = 23;
		this.department = "ece";
		this.marks = new int[] {23,45,67};
				
	}
	//parameterized
	demo(String name,int rollNo,int age,String department,int[] marks){
		
		this.name = name;
		this.rollNo = rollNo;
		this.age = age;
		this.department = department;
		this.marks = marks;
		
	}
	//copy constructor
	demo(demo std1){
		this.name = std1.name;
		this.rollNo = std1.rollNo;
		this.age =std1.age;
		this.department = std1.department;
		this.marks = std1.marks;
				    	
	}
	
	
	void average() {
		int sum=0;
		for(int i=0;i<marks.length;i++) {
			sum+=marks[i];
			}
		int average= sum/marks.length;
		System.out.println(average);
		}
	
	void display() {
		System.out.println("ROllNO"+ rollNo);
		System.out.println("AGE"+ age);
		System.out.println("DEPARTMENT"+ department);
		System.out.println("MARKS"+ Arrays.toString( marks));
	}

}
----------------------------------------------------------------------
public class Main {
    public static void main(String[] args) {
    	
    	//classname objname = new classname;
    	demo std1 = new demo();
    	std1.rollNo =140;
    	std1.age= 19;
    	std1.department ="CSE";
    	std1.marks= new int[] {23,45,67,78,90};
    	
    	std1.display();
    	std1.average();

    	
    	demo std2 = new demo();
    	std2.rollNo =156;
    	std2.age= 120;
    	std2.department ="CSE";
    	std2.marks= new int[] {25,40,67,78,90};
    	
    	std2.display();
    	std2.average();
    	//parameterized
    	
    	demo m3  = new demo("kalai", 104, 19, "it",new int[] {56,78,89,90});
    	m3.display();
    	m3.average();
    	//copy constructor
    	
    	demo m4 = new demo(std2);
    	m4.display();
    	m4.average();
    	
    	
    }
}