import java.util.Scanner;

public class CountFrequencyElementArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int n = sc.nextInt();
        int[]a = new int[n];
        int large=0;
        System.out.println("enter elemets");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
            if (a[i]>large) {
                large=a[i];
            }
        }
        int[]b = new int[large+2];
        for(int i=0;i<n;i++){
           b[a[i]]++;
        }

        for(int i=0;i<b.length;i++){
            if (b[i]>=1) {
                System.out.println("Element :"+i+" :presents :"+b[i]+": times");
            }
        }
    }
}
