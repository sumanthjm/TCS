import java.util.Scanner;

public class LongestPalindromicSubstring {

    public static boolean prime(String s) {
        String s1 = new StringBuilder(s).reverse().toString();
        if (s1.equals(s)) {
            return true;
        } else {
            return false;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a String ");
        String str1 = sc.next();
        // boolean found = false;
        int large = 0;
        int n = str1.length();
        int start=0;
        int end=0;
        // boolean result=prime(str1);
        char array1[] = str1.toCharArray();
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                String curValue = "";
                boolean isPrime;
                for (int m = i; m <= j; m++) {
                    curValue = curValue + array1[m];
                    if (prime(curValue)) {
                        // found = true;
                        if (curValue.length() > large) {
                            start = i;
                            end = j;
                            large = curValue.length();
                        }
                    }
                }
            }
        }
        for(int i=start;i<=end;i++){
            System.out.print(array1[i]);
        }
        // System.out.println(result);
    }
}
