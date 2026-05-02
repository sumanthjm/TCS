import java.util.Scanner;

public class PowerofNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a base and exponential ");
        int b=sc.nextInt();
        int e=sc.nextInt();
        int result=(int)Math.pow(b, e);
        System.out.println(result);
    }
}
