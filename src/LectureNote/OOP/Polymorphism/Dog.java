package LectureNote.OOP.Polymorphism;

public class Dog extends Animal{

    // Method overriding
    @Override
    public void makeSound() {
        System.out.println("Dog barks");
    }
}
