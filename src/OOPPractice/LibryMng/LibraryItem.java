package OOPPractice.LibryMng;

public class LibraryItem {
    private String title;
    private String id;
    private boolean isCheckedOut;

    public LibraryItem(String title,String id){
        this.title = title;
        this.id = id;
    }

    public void checkOut(){

        if(isCheckedOut == false){
            isCheckedOut = true;
            System.out.println("This book has been checked out !!!! ");
        }else{
            System.out.println("This book already checked out !!!!");
        }
    }

    public void returnItem(){
        if(isCheckedOut == true){
            isCheckedOut = false;
            System.out.println("This book has been returned");
        }else{
            System.out.println("This book not checkd out");        }
    }

    public void displayInfo(){
        System.out.println("Book Name     ---->>>>> " + title);
        System.out.println("Book ID       --->>>>> " + id);
        System.out.println("Book Status   --->>>>> " + isCheckedOut);
    }

}
