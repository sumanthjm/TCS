import java.util.Scanner;

public class LongestSubstringWithoutRepeating {
    public static boolean checkSubString(String s) {
    
        char array1[]=s.toCharArray();
        for (int i = 0; i < array1.length-1; i++) {
            for (int j = i+1; j <= array1.length-1; j++){
                if (array1[i]==array1[j]) {
                    return false;
                }
            }
        }
        return true;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a String ");
        String str1 = sc.next();
        // boolean found = false;
        int large = 0;
        int n = str1.length();
        int start = 0;
        int end = 0;
        // boolean result=prime(str1);
        char array1[] = str1.toCharArray();
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                String curValue = "";
                boolean isPrime;
                for (int m = i; m <= j; m++) {
                    curValue = curValue + array1[m];
                    if (checkSubString(curValue)) {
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
        System.out.println("-----------------------");
        for (int i = start; i <= end; i++) {
            System.out.print(array1[i]);
        }
        System.out.println();
        System.out.println(large);
    }
}
