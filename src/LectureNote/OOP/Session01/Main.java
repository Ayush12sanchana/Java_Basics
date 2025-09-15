package LectureNote.OOP.Session01;

public class Main {

    public static void main(String[] args){
        StudentDetails st = new StudentDetails();

        st.setsId(001);
        System.out.println(st.getsId());

        st.setsName("Malshan");
        System.out.println(st.getsName());

    }
}
