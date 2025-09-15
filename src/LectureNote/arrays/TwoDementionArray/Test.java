package LectureNote.arrays.TwoDementionArray;

public class Test {

    public static void main(String[] args)
    {
        // Create a two-dimensional array to get student marks and name
        String[][] students = {
                {"Alice", "85"},
                {"Bob", "90"},
                {"Charlie", "78"},
                {"Diana", "88"}
        };

        // Print student names and marks
        System.out.println("Student Names and Marks:");
        for (int i = 0; i < students.length; i++) {
            System.out.println("Name: " + students[i][0] + ", Marks: " + students[i][1]);
        }

    }
}
