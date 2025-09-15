package firstsession.Session01;

public class StudentDetails {

    public static void main(String[] args){
        int x = 500000;
        int y = 9097890;
        int anz = getAnz(x,y);
        System.out.println(anz);
    }
    public static int getAnz(int a,int b){
        int anz = a + b;
        return anz;
    }
}
