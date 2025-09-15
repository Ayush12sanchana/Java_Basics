package JavaSortingInterview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ascending {
    public static void main(String[] args) {
        List<Integer> prices = Arrays.asList(100, 90, 20, 200, 250);

        List<Integer> sorted = new ArrayList<>(prices);
        Collections.sort(sorted);
        System.out.print("{ ");

        for(int num : sorted)
        {
            System.out.print(num+ " | ");
        }
        System.out.print(" }");
    }
}
