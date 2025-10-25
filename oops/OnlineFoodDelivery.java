import java.util.Scanner;

class OnlineFoodDelivery {
    String restaurantName;
    int foodItem;
    String deliveryPartner;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OnlineFoodDelivery onlineFood = new OnlineFoodDelivery();
        System.out.println("Welcome to OnlineFoodDelivery!!");
        System.out.print("Enter restaurant name: ");
        onlineFood.restaurantName = sc.nextLine();
        System.out.print("Enter food item number: ");
        onlineFood.foodItem = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter your delivery partner name: ");
        onlineFood.deliveryPartner = sc.nextLine();
        System.out.print("Enter quantity: ");
        double qty = sc.nextDouble();

        System.out.print("Enter price per item: ");
        double price = sc.nextDouble();
        double totalBill = qty * price;

        System.out.println("Restaurant Name: " + onlineFood.restaurantName+"Food Item Number: " + onlineFood.foodItem+"Delivery Partner: " 
		+ onlineFood.deliveryPartner+"Quantity: " + qty+"Price per Item: " + price+"Total Bill: " + totalBill);
        
	}
}

