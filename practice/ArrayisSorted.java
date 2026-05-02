import java.util.Arrays;
import java.util.Scanner;

public class ArrayisSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int n = sc.nextInt();
        int[]a = new int[n];
        int []b=a;
        System.out.println("enter elemets");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        boolean sort=true;
        for(int i=0;i<n-1;i++){
            if(a[i]>a[i+1]){
                sort=false;
            }
        }
        System.out.println(Arrays.toString(b));
        if (sort) {
            System.out.println("Sorted");
        }
        else{
            System.out.println("Not Sorted");
        }
    }
}
