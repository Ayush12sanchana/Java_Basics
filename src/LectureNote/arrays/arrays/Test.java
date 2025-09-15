package LectureNote.arrays.arrays;

public class Test {

    public static void main(String[] args)
    {
        //Initialize array
        String[] StudentsNames = new String[5];

        //add values to array
        StudentsNames[0] = "Derek";
        StudentsNames[1] = "Alicent";
        StudentsNames[2] = "Scott";
        StudentsNames[3] = "Stiles";
        StudentsNames[4] = "lydia";

        //Print array details
        for(int i =0; i < StudentsNames.length; i++){
            System.out.println("students name : " + StudentsNames[i]);
        }


    }
}
