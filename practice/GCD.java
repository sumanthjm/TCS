import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int small=(n1<n2)? n1:n2;
        int big=(n1>n2)? n1:n2;
        int gcd=0;
        if(n1==n2){
            System.out.println("GCD :"+n1);
            return;
        }
        else if(small<0&&big%small==0){
            System.out.println("GCD :"+small);
            System.out.println("LCM :"+big);
            return;
        }
        else if(small==0){
            System.out.println("GCD :"+big);
            System.out.println("LCM :"+small);
            return;
        }
        else{
            for(int i=1;i<=small;i++){
                if(n1%i==0 && n2%i==0){
                    gcd=i;
                } 
            }
        }
        System.out.println("GCD :"+gcd);
        int lcm=(n1*n2)/gcd;
        System.out.println("LCM :"+lcm);
    }
}
