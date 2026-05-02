import java.util.Scanner;

public class FindMissingNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size :");
        int n=sc.nextInt();
        System.out.println("Enter array elements :");
        int array1[]=new int[n];
        int large=0;
        for(int i=0;i<n;i++){
            array1[i]=sc.nextInt();
            if(array1[i]>large){
                large=array1[i];
            }
        }
        int pos[]=new int[large+1];
        for(int i=0;i<n;i++){
            pos[array1[i]]++;
        }
        System.out.println("Missed elements are :");
        for(int i=0;i<pos.length;i++){
            if (pos[i]==0) {
                System.out.print(i+" ");
            }
        }
    }
}
