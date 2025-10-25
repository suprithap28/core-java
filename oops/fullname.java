import java.util.Scanner;

 class fullName{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Name: ");
        String first = sc.nextLine();

        System.out.print("Enter Middle Name (press Enter to skip): ");
        String middle = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine();

        
        String fullName = first + (middle.isEmpty() ? "" : " " + middle) + " " + last;

        System.out.println("\nFull Name: " + fullName);
        System.out.println("Length of Full Name: " + fullName.length());
    }
}