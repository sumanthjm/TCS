// import java.util.Scanner;

// public class TransposeofMatrix {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int r = sc.nextInt(), c = sc.nextInt();
//         int[][] a = new int[r][c];
//         for (int i = 0; i < r; i++)
//             for (int j = 0; j < c; j++)
//                 a[i][j] = sc.nextInt();
//         for (int j = 0; j < c; j++) {
//             for (int i = 0; i < r; i++) {
//                 System.out.print(a[i][j] + " ");
//             }
//             System.out.println();
//         }

        
//     }
// } 


import java.util.Scanner;

public class TransposeofMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = sc.nextInt();
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        int trans[][]=new int[c][r];
         for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(a[i][j] + " ");
                trans[j][i]=a[i][j];
            }
            System.out.println();
        }
        System.out.println("-------");
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                System.out.print(trans[j][i] + " ");
                // trans[j][i]=a[i][j];
            }
            System.out.println();
        }
        System.out.println("-------");
// ---------- reverse
        int reversed[][]=new int[c][r];
        for (int j = 0; j < c; j++) {
            for (int i = r-1; i >=0; i--) {
                reversed[j][(i*(-1))+2]=trans[j][i];
            }
            System.out.println();
        }
        
         for (int i = 0; i < c; i++){
             for (int j = 0; j < r; j++){
                 System.out.print(reversed[i][j]+ " ");
             }
             System.out.println();
         }
    }
} 
