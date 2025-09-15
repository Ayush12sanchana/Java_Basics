package OOPPractice.LibryMng;

public class LibraryTest {

    public static void main(String[] args){

        Book book1 = new Book("Harry Potter","B001", "J. K. Rowling");
        Magazine magazine1 = new Magazine("TimeS", "M001",102);

        System.out.println("Mag Details");
        magazine1.displayInfo();
        System.out.println("--------------------");

        System.out.println("Book Details");
        book1.displayInfo();
        System.out.println("--------------------");

        magazine1.checkOut();
        book1.checkOut();

        System.out.println("----------------");

        System.out.println("Mag Details");
        magazine1.displayInfo();
        System.out.println("--------------------");

        System.out.println("Book Details");
        book1.displayInfo();
        System.out.println("--------------------");

        magazine1.returnItem();
        book1.returnItem();

        System.out.println("Mag Details");
        magazine1.displayInfo();
        System.out.println("--------------------");

        System.out.println("Book Details");
        book1.displayInfo();
        System.out.println("--------------------");



    }
}
