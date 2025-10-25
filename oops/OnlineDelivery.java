import java.util.Scanner;

class OnlineFoodDelivery {
    String resturantName;
	int Fooditem;
	static String deliverypartner;
	
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		OnlineFoodDelivery onlineFoodDelivery=new OnlineFoodDelivery();
		
		System.out.println("Welcome onlineFoodDelivery!!");
		System.out.println("Enter resturant name:");
		OnlineFoodDelivery.resturantName=sc.next();
		System.out.println("Enter Fooditem number:");
		OnlineFoodDelivery .fooditem=sc.next();
		System.out.println("enter you deliverypartner name:");
		OnlineFoodDelivery.deliverypartner=sc.next();
		System.out.println("enter  Quantity:");
		int qty=sc.next();
		System.out.println("enter price item:");
		double price=sc.nextdouble();
		System.out.println("enter totalbill:");
		double totalbill=qty*price;
		System.out.println("resturantName"+OnlineFoodDelivery.resturantName+"fooditem"+OnlineFoodDelivery .fooditem
	+"deliverypartne"+OnlineFoodDelivery.deliverypartner);

		
	}
}
		
		
		
		