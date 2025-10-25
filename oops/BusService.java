import java.util.Scanner;  

class BusService{
  String from;
  String to;
  static String serviceProvider;

public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	BusService busService=new BusService();
	
	System.out.println("welcome to Bus Sevices!!!");
	System.out.println("Enter yourService Provider:");
	BusService.serviceProvider=sc.next();
	System.out.println("Enter the source location:");
	busService.from=sc.next();
	System.out.println("Enter the destination location:");
	busService.to=sc.next();
	System.out.println("Enter how many kms your travelling:");
	double kms=sc.nextDouble();
	double perkms=10;
	double fees=kms*perkms;
	System.out.println("From"+busService.from+"to"+busService.to+"by"+BusService.serviceProvider+"is charging INR"+fees);
  }
}

	
	