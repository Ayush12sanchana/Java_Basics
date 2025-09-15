package PassPapers.Paper2018.Theory.Q5;

public class Memeber {

    int memberShipNo;
    String name;
    String address;

    public void accept(int mno,String nm,String addr)
    {
        memberShipNo = mno;
        name = nm;
        address = addr;
    }

    public void show(){
        System.out.println("MemberShip Number  --> " + memberShipNo);
        System.out.println("MemberShip Number  --> " + name);
        System.out.println("MemberShip Number  --> " + address);
    }

}
