import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size ");
        int n=sc.nextInt();
        boolean found=false;
        int array1[] =new int[n];
        System.out.println("enter array elements ");
        for(int i=0;i<n;i++){
            array1[i]=sc.nextInt();
        }
        Arrays.sort(array1);
        System.out.println("Enter search elements ");
        int key=sc.nextInt();
        int start=0;
        int end=n-1;
        while (start<=end) {
            int mid=(start+end)/2;
            if(array1[mid]==key){
                System.out.println("Found at Index:"+mid);
                found=true;
                return;
            }
            else if(key<array1[mid]){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        if (!found) {
            System.out.println("Not Found");
        }
    }
}
