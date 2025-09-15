package JavaSortingInterview;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class Descending {

    public static void main(String[] args) {
        List<Integer> scores = Arrays.asList(95, 90, 85, 80,20);

        List<Integer> revSorted = new ArrayList<>(scores);
        revSorted.sort(Collections.reverseOrder());

        System.out.print("{ ");
        for(int num : revSorted)
        {
            System.out.print(num+ " | ");
        }
        System.out.print(" }");


        }
}
