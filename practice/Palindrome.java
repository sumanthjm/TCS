import java.util.Scanner;

// public class Palindrome {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         int n=sc.nextInt();
//         int n2=n;
//         int reverse=0;
//         int digit=0;
//         while (n!=0) {
//             digit=n%10;
//             reverse=reverse*10+digit;
//             n=n/10;
//         }
//         String result=(n2==reverse)? "Palindrom":"not palindrom";
//         System.out.println(result);
//     }
// }

// for string using String bvuilder 
// public class Palindrome {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         String n=sc.nextLine();
//         char [] arry1=new char[n.length()];
//         arry1=n.toCharArray();
//         StringBuilder s2=new StringBuilder(n);
//         s2=s2.reverse();
//         System.out.println(s2);
//         String result=((s2.toString()).equals(n))? "Palindrom":"not palindrom";
//         System.out.println(result);
//     }
// }

// for string with using array

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        char[] arry1 = new char[n.length()];
        char[] arry2 = new char[n.length()];
        arry1 = n.toCharArray();
        int length = n.length() - 1;
        for (int i = 0; i <= length; i++) {
            arry2[i] = arry1[length - i];
        }
        String s2 = new String(arry2);
        System.out.println(s2);
        String result = ((s2.toString()).equals(n)) ? "Palindrom" : "not palindrom";
        System.out.println(result);
    }
}