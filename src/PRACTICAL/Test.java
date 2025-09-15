package PRACTICAL;

public class Test {
    public static void main(String[] args)
    {
        int[] array={2,5,4,1,7,9,4,6};

        System.out.println("Unsorted array");
        for(int value: array)
        {
            System.out.print(value + " ");
        }

        System.out.println(" ");
        shorting(array);
        System.out.println("shorted array");
        for(int value: array)
        {
            System.out.print(value + " ");
        }

    }

    static void shorting(int [] arr)
    {
        int n = arr.length;

        for(int i = 0;i<n;i++)
        {
            for(int j = 0; j < n -i -1; j++)
            {
                if(arr[j] > arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }

}
