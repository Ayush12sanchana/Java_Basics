package PassPapers.Paper2018.Theory.Q5;

public class Mian {

    public static void main(String []args)
    {
        Memeber member1 = new Memeber();
        System.out.println("Member 1 Details");
        member1.accept(1001,"Geetha","Jaffna");
        member1.show();


        System.out.println("\n Member 2 Details");
        Memeber member2 = new Memeber();
        member2.accept(1002,"Hemantha","Colombo");
        member2.show();
    }
}
