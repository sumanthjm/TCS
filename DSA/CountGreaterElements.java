import java.util.Scanner;

public class CountGreaterElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Your code here
        int n=sc.nextInt();
        int array1[]=new int[n];
        for(int i=0;i<n;i++){
            array1[i]=sc.nextInt();
        }
        int count=1;
        for(int i=1;i<=n-1;i++){
            if (array1[i-1]>array1[i]) {
                count++;
            }
        }
        System.out.println(count);
    }
}
