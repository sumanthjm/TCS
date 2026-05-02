// decimal to binary using Integer.toBinaryString();
// import java.util.Scanner;
// public class DecimaltoBinary {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a decimal number ");
//         int b=sc.nextInt();
//         String binary=Integer.toBinaryString(b);
//         System.out.println(binary);
//     }
// }



// --- using manual methods


import java.util.Scanner;
public class DecimaltoBinary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a decimal number ");
        int d=sc.nextInt();
        String binary="";
        int reminder=0;
        while (d>0) {
            reminder=d%2;
            binary=reminder+binary;
            d=d/2;
        }
        System.out.println(binary);
    }
}
