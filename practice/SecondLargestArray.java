import java.util.Scanner;

public class SecondLargestArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int secondLargest=0;
        int size=0;
        System.out.println("Enter array length");
        int n=sc.nextInt();
        int []array1=new int[n];
        System.out.println("Enter array Elements");
        for(int i=0;i<n;i++){
            array1[i]=sc.nextInt();
            if (array1[i]>size) {
                size=array1[i];
            }
        }
        int []array2=new int[size+2];
        for(int i=0;i<n;i++){
            array2[array1[i]]++;
        }
        int count=0;
        for(int i=array2.length-1;i>0;i--){
            if (array2[i]>0) {
                count++;
            }
            if (count==2) {
                System.out.println("Second largest :"+i);
                return;
            }
        }
        System.out.println("Second largest :"+size);
    }
}
