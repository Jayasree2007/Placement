package practice_java;
import java.util.Arrays;


public class demo {
	
	int rollNo;
	int age;
	String department;
	int[] marks;
	
	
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
------------------------------------------------------
package practice_java;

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
    	
    	
    }
}