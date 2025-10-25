import java.util.Scanner;

class Student2{
 public static void main(String[]args){
   Scanner sc=new Scanner(System.in);
    System.out.println("welcome student Grade portal!!");
    System.out.println("Enter your  MARKS:");
	int marks=sc.nextInt();
	if(marks>=90){
		System.out.println(" grade: A grader Topper");
		}else if(marks>=75){
			System.out.println("grade:B Average "); 	
	}else if(marks<50){
		System.out.println("grade:C grader");
		}
	}
}