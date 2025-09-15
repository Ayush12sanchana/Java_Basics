package PRACTICAL;

import java.util.HashSet;
import java.util.Set;

public class test02 {

    public static void main(String[] args)
    {
        int[] array = {2,2,3,4,5,7,5,7,1};
        Set<Integer> uniqueSet= new HashSet<>();
        Set<Integer> duplicateSet= new HashSet<>();

        for(int num: array)
        {
            if(!uniqueSet.add(num))
            {
                duplicateSet.add(num);
            }
        }
        System.out.print(uniqueSet + " ");
        System.out.println("");
        System.out.println(duplicateSet + " ");

    }
}
