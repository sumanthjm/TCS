import java.util.Scanner;

public class RotateArrayRightby1Position {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size Of an array ");
        int n = sc.nextInt();

        System.out.println("Enter array Elements");
        int array1[] = new int[n];

        for (int i = 0; i < n; i++) {
            array1[i] = sc.nextInt();
        }

        System.out.println("Enter how many shift u want ");
        int shift = sc.nextInt();

        int rotate = 0;
        rotate = shift % n;   // ✅ fixed

        // print last part
        for (int i = n - rotate; i < n; i++) {
            System.out.print(array1[i] + " ");
        }

        // print first part
        for (int i = 0; i < n - rotate; i++) {
            System.out.print(array1[i] + " ");
        }
    }
}