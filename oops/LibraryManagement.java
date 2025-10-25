import java.util.Scanner;

class LibraryManagement{
    String bookTitle;
    String author;
    String isbn;
    static String libraryName ;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryManagement lib = new LibraryManagement();

        System.out.println(" Welcome to libraryName ");
        System.out.print("Enter Book Title: ");
        lib.bookTitle = sc.nextLine();
        System.out.print("Enter Author Name: ");
        lib.author = sc.nextLine();
        System.out.print("Enter ISBN Number: ");
        lib.isbn = sc.nextLine();
        System.out.print("Enter number of borrow days: ");
        int borrowDays = sc.nextInt();
        System.out.print("Enter fine per day: ");
        double finePerDay = sc.nextDouble();
        double totalFine = borrowDays * finePerDay;
        System.out.println( "Book: " + lib.bookTitle + " by " + lib.author+"ISBN: " + lib.isbn+"Borrowed for "
		+ borrowDays + " days"+"Total Fine: Rs " + totalFine);
    }
}
