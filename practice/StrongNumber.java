import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a  number ");
        int n=sc.nextInt();
        int n2=n;
        int rem=0;
        int sum=0;
        while (n!=0) {
            rem=n%10;
            int fact=1;
            if(rem!=0){
                for(int i=1;i<=rem;i++){
                    fact=fact*i;
                }
                sum=sum+fact;
            }
            if (rem==0) {
                sum=sum+1;
            }
            
            n=n/10;
        }
        if (n2!=0&&sum==n2) {
            System.out.println(sum);
            System.out.println("Strong Number");
        }
        else {
            sum=1;
            System.out.println(sum);
            System.out.println("Not Strong Number");
        }
    }
}
