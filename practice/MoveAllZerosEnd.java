import java.util.Scanner;

public class MoveAllZerosEnd {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter size Of an array ");
        int n=sc.nextInt();
        System.out.println("Enter array Elements  ");
        int array1[]=new int[n];
        for(int i=0;i<n;i++){
            array1[i]=sc.nextInt();
        }
        int count=0;
        for(int i=0;i<n;i++){
            if (array1[i]==0) {
                count++;
            }
            else{
                System.out.print(array1[i]+ " ");
            }
        }
         for(int i=1;i<=count;i++){
                System.out.print("0 ");
        }

    }
}
