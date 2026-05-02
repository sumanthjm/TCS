// import java.util.*;

// public class Anagram {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter first string: ");
//         String a = sc.nextLine();

//         System.out.print("Enter second string: ");
//         String b = sc.nextLine();

//         // normalize
//         a = a.replaceAll("\\s", "").toLowerCase();
//         b = b.replaceAll("\\s", "").toLowerCase();

//         char[] arr1 = a.toCharArray();
//         char[] arr2 = b.toCharArray();

//         Arrays.sort(arr1);
//         Arrays.sort(arr2);

//         if (Arrays.equals(arr1, arr2)) {
//             System.out.println("Anagram");
//         } else {
//             System.out.println("Not Anagram");
//         }
//     }
// }

//without using array.sort

import java.util.*;
public class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String a = sc.nextLine();

        System.out.print("Enter second string: ");
        String b = sc.nextLine();

        // normalize
        a = a.replaceAll("\\s", "").toLowerCase();
        b = b.replaceAll("\\s", "").toLowerCase();

        char[] arr1 = a.toCharArray();
        char[] arr2 = b.toCharArray();

        // 🔥 Selection Sort
        selectionSort(arr1);
        selectionSort(arr2);

        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }

    // Selection Sort Method
    public static void selectionSort(char[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // swap
            char temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
}