// Max Subarray Sum
// Description: Find the maximum sum of a contiguous subarray.

// import java.util.Scanner;

// public class KadanesAlgorithm {

//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter size of an array ");
//         int n=sc.nextInt();
//         System.out.println("Enter array element ");
//         int array1[]=new int[n];
//         for(int i=0;i<n;i++){
//             array1[i]=sc.nextInt();
//         }
//         int start=0;
//         int end=0;
//         int totalSum=Integer.MIN_VALUE;
//         for(int j=0;j<n;j++){
//             for(int k=j;k<n;k++){
//                 int currentSum=0;
//                 int curStart=j;
//                 int curend=k;
//                 for(int m=j;m<=k;m++){

//                     currentSum+=array1[m];
//                 }
//                 if (currentSum>totalSum) {
//                     totalSum=currentSum;
//                     start=curStart;
//                     end=curend;

//                 }
//             }
//         }
//         System.out.println(totalSum);
//         System.out.println("Indies are ");
//         for(int i=start;i<=end;i++){
//             System.out.print(array1[i]+" ");
//         }
//     }
// }

// -------- using Math.max  methods

import java.util.Scanner;

public class KadanesAlgorithm {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of an array ");
        int n = sc.nextInt();
        System.out.println("Enter array element ");
        int array1[] = new int[n];
        for (int i = 0; i < n; i++) {
            array1[i] = sc.nextInt();
        }
        int currentSum = array1[0];
        int maxSum = array1[0];

        for (int i = 1; i < n; i++) {
            currentSum = Math.max(array1[i], currentSum + array1[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println(maxSum);
    }
}