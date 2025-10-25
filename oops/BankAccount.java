import java.util.Scanner;

class BankAccount {
    int accountNumber;
    String accountHolder;
    double balance;
    static String bankName = "ABC National Bank";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount();

        System.out.println(" Welcome to bankName");
        System.out.print("Enter Account Number: ");
        acc.accountNumber = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Account Holder Name: ");
        acc.accountHolder = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        acc.balance = sc.nextDouble();

        System.out.print("Enter Deposit Amount: ");
        double depositAmount = sc.nextDouble();
        System.out.print("Enter Withdraw Amount: ");
        double withdrawAmount = sc.nextDouble();
        double newBalance = acc.balance;
        System.out.println("Account Number:" + acc.accountNumber +"Account Holder: " + acc.accountHolder 
		+"New Balance: Rs. " + newBalance);
	}
}
        
