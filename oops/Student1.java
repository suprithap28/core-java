import java.util.Scanner;

class Student1{
 public static void main(String[]args){
   Scanner sc=new Scanner(System.in);
    System.out.println("welcome student result portal!!");
    System.out.println("Enter your  marks:");
	int marks=sc.nextInt();
	if(marks>=35){
		System.out.println(" Result:passed");
		
	}else{
		System.out.println("Result: failed");
	}
 }
}
 
 