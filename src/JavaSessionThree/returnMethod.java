package JavaSessionThree;
public class returnMethod {
    public static void main(String[] args){
        String userName = getName();
        double result = getAVG(350,5);

        System.out.println("Student Name = " + userName);
        System.out.println("Result = " + result);
    }
    public static String getName(){
        String name = "Ayush";
        return name;
    }
    public static Double getAVG(double totalSubjectMark,double subject){
        double avgMark = totalSubjectMark / subject;
        return avgMark;
    }
}
