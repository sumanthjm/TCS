import java.util.Scanner;

public class LinearSearch {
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
        System.out.println("Enter search elements ");
        int key=sc.nextInt();
        for(int i=0;i<n;i++){
            if(array1[i]==key){
                System.out.println(" Elements found at index :"+i);
                found=true;
            }
        }
        if (!found) {
            System.out.println(" Elements Not found" );
        }
    }
}
