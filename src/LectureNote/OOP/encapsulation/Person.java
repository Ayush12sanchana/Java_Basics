package LectureNote.OOP.encapsulation;

public class Person {
    // Private fields (attributes) of the Person class
    private String name;
    private int age;

    public void setName(String pname){

        this.name = pname;
    }

    public String getName()
    {
        return name;
    }
    public void setAge(int pAge){
        this.age = pAge;
    }

    public int getAge(){
        return age;
    }
}
