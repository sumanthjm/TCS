// -----------Simple merge no sorting

// import java.util.Arrays;
// import java.util.Scanner;

// public class MergeTwoArrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter array 1 size");
//         int n1 = sc.nextInt();
//         int[]a = new int[n1];
//         System.out.println("enter Array 1 elemets");
//         for(int i=0;i<n1;i++){
//             a[i]=sc.nextInt();
//         }
//         System.out.println("Enter array 2 size");
//         int n2 = sc.nextInt();
//         int[]b = new int[n2];
//         System.out.println("enter Array 2 elemets");
//         for(int i=0;i<n2;i++){
//             b[i]=sc.nextInt();
//         }
//         int sum[]=new int[n1+n2];
//         for(int i=0;i<n1;i++){
//             sum[i]=a[i];
//         }
//         for(int i=0;i<n2;i++){
//             sum[i+n1]=b[i];
//         }
//         System.out.println(Arrays.toString(sum));
//     }
// }


// 2. Merge Two Sorted Arrays


// import java.util.Arrays;
// import java.util.Scanner;

// public class MergeTwoArrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter array 1 size");
//         int n1 = sc.nextInt();
//         int[]a = new int[n1];
//         System.out.println("enter Array 1 elemets");
//         int large=0;
//         for(int i=0;i<n1;i++){
//             a[i]=sc.nextInt();
//             if (a[i]>large) {
//                 large=a[i];
//             }
//         }
//         System.out.println("Enter array 2 size");
//         int n2 = sc.nextInt();
//         int[]b = new int[n2];
//         System.out.println("enter Array 2 elemets");
//         for(int i=0;i<n2;i++){
//             b[i]=sc.nextInt();
//             if (b[i]>large) {
//                 large=b[i];
//             }
//         }
//         int merge[]=new int[large+2];
//         for(int i=0;i<n1;i++){
//             merge[a[i]]++;
//         }
//         for(int i=0;i<n2;i++){
//             merge[b[i]]++;
//         }
//         for(int i=0;i<merge.length;i++){
//             if (merge[i]>=1) {
//                 System.out.print(i+" ");
//             }
//         }
//     }
// }




// With Duplicates
// Array 1: [1, 2, 2]
// Array 2: [2, 3, 4]
// [1, 2, 2, 2, 3, 4]

// import java.util.Arrays;
// import java.util.Scanner;

// public class MergeTwoArrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter array 1 size");
//         int n1 = sc.nextInt();
//         int[]a = new int[n1];
//         System.out.println("enter Array 1 elemets");
//         int large=0;
//         for(int i=0;i<n1;i++){
//             a[i]=sc.nextInt();
//             if (a[i]>large) {
//                 large=a[i];
//             }
//         }
//         System.out.println("Enter array 2 size");
//         int n2 = sc.nextInt();
//         int[]b = new int[n2];
//         System.out.println("enter Array 2 elemets");
//         for(int i=0;i<n2;i++){
//             b[i]=sc.nextInt();
//             if (b[i]>large) {
//                 large=b[i];
//             }
//         }
//         int merge[]=new int[large+2];
//         for(int i=0;i<n1;i++){
//             merge[a[i]]++;
//         }
//         for(int i=0;i<n2;i++){
//             merge[b[i]]++;
//         }
//         for(int i=0;i<merge.length;i++){
//             if (merge[i]>=1) {
//                 for(int j=1;j<=merge[i];j++){
//                     System.out.print(i+" ");
//                 }
//             }
//         }
//     }
// }


// Negative Numbers
// Array 1: [-3, -1, 2]
// Array 2: [-2, 0, 4]
// [-3, -2, -1, 0, 2, 4]



import java.util.Arrays;
import java.util.Scanner;

public class MergeTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array 1 size");
        int n1 = sc.nextInt();
        int[]a = new int[n1];
        System.out.println("enter Array 1 elemets");
        int large=0;
        for(int i=0;i<n1;i++){
            a[i]=sc.nextInt();
            if (a[i]>large) {
                large=a[i];
            }
        }
        System.out.println("Enter array 2 size");
        int n2 = sc.nextInt();
        int[]b = new int[n2];
        System.out.println("enter Array 2 elemets");
        for(int i=0;i<n2;i++){
            b[i]=sc.nextInt();
            if (b[i]>large) {
                large=b[i];
            }
        }
        int merge[]=new int[9999999];
        int mergeNeg[]=new int[9999999];
        for(int i=0;i<n1;i++){
            if(a[i]>=0){
                merge[a[i]]++;
            }
            if (a[i]<0) {
                int val1=a[i]*(-1);
                mergeNeg[val1]++;
            } 
        }
        for(int i=0;i<n2;i++){
            if(b[i]>=0){
                merge[b[i]]++;
            }
            if (b[i]<0) {
                int val2=b[i]*(-1);
                mergeNeg[val2]++;
            }
        }
        for(int i=mergeNeg.length-1;i>0;i--){
            if (mergeNeg[i]>=1) {
                for(int j=1;j<=mergeNeg[i];j++){
                    System.out.print((i)*(-1)+" ");
                }
            }
        }
        for(int i=0;i<merge.length;i++){
            if (merge[i]>=1) {
                for(int j=1;j<=merge[i];j++){
                    System.out.print(i+" ");
                }
            }
        }
    }
}
