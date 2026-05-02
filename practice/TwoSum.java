import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size and array elements   ");
        int n = sc.nextInt();
        int target = sc.nextInt();
        int a1[] = new int[n];
        for (int i = 0; i < n; i++) {
            a1[i] = sc.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a1[i] + a1[j] == target) {
                    System.out.println(i + "," + j);
                }
            }
        }

    }
}
