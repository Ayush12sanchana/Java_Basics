package PassPapers.Paper2021.Theory.Q2;

public class Main {
    public static void main(String[] args) {
        int count = 0;
        int number =2;
        int sum = 0;
        while(count < 100){
            boolean isPrime = true;
            for(int i = 2; i < number;i++){
                if(number%i==0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime == true){
                sum=sum+number;
                count++;
            }
            number++;
        }
        System.out.println("FFinsl Result iss : " + sum);

    }
}
