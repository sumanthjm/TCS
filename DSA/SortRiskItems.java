import java.util.Arrays;
import java.util.Scanner;

public class SortRiskItems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Your code here
        int n=sc.nextInt();
        int array1[]=new int[n];
        for(int i=0;i<n;i++){
            array1[i]=sc.nextInt();
        }
        Arrays.sort(array1);
        System.out.println(Arrays.toString(array1));
    }
}
