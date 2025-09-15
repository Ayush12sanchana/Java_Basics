package LectureNote.OOP.inheritance;

public class Main {

    public static void main(String[] args) {

        //Cat Object
        Cat cat1 = new Cat();
        cat1.animalColor = "black";
        cat1.weight = 10;
        cat1.height = 4;
        cat1.eat();

        //Dog Object
        Dog dog1 = new Dog();
        dog1.animalColor = "Brown";
        dog1.weight = 40;
        dog1.height = 12;
        dog1.eat();
    }

}
