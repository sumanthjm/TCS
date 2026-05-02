import java.util.Scanner;

public class ToggleBits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // count number of bits
        int bits = Integer.toBinaryString(n).length();
        
        // create mask (all 1s of same length)
        int mask = (1 << bits) - 1;

        // toggle bits-
        int result = n ^ mask;

        System.out.println(result);
    }
}

// bits = 4
// mask = 1111 (15)
// 10 ^ 15 = 5