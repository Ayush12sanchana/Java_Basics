package InClzOOP.Encapsulation;

public class StudentDetails {
    private int ID;
    private String name;
    private int age;
    private String mail;
    public void setID(int PID){
       this.ID =  PID;
    }
    public void setName(String pName){
        this.name = pName;
    }
    public void setAge(int pAge){
        this.age = pAge;
    }
    public void setMail(String pMail){
        this.mail = pMail;
    }
    public int getID(){
        return ID;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getMail(){
        return mail;
    }

}
