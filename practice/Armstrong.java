import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int n1=n;
        int n2=n;
        int sum=0;
        int digit=0;
        int digits=0;
        while (n1!=0) {
            digits++;
            n1=n1/10;
        }
        while (n2!=0) {
            digit=n2%10;
            sum=(int)(sum+Math.pow(digit, digits));
            n2=n2/10;
        }
        String result=(sum==n)? "Armstrong": "not arms";
        System.out.println(result);
    }    
}
