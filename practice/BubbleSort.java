import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

// 📊 Range Explanation (Main Concept)
// 🔹 Pass 1 (i = 0)

// j < n-1-i → j < 4-1-0 → j < 3
// j = 0, 1, 2
// 👉 Comparisons:

// (0,1)

// (1,2)

// (2,3)

// 👉 After this → largest element fixed at last index

// 🔹 Pass 2 (i = 1)

// j < 4-1-1 → j < 2
// j = 0, 1
// 👉 Comparisons:

// (0,1)

// (1,2)

// 👉 Last element already sorted → skipped

// 🔹 Pass 3 (i = 2)

// j < 4-1-2 → j < 1
// j = 0
// 👉 Comparisons:

// (0,1)

// 🔹 Pass 4 (i = 3)

// i < n-1 → i < 3 ❌ stop
