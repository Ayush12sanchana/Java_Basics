package LectureNote.OOP.Session01;

public class StudentDetails {

    private int sId;
    private String sName;
    private String NIC;

    public StudentDetails(){
    }
    public StudentDetails(int studentId, String studentName, String studentNIC){
        this.sId=studentId;
        this.sName=studentName;
        this.NIC =studentNIC;
    }
    public void setsId(int UserID){
        this.sId = UserID;
    }
    public int getsId(){
        return sId;
    }

    public void setsName(String UserName){
        this.sName = UserName;
    }
    public String getsName(){
        return sName;
    }

}
