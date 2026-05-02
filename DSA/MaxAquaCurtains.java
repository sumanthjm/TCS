import java.util.Scanner;

public class MaxAquaCurtains {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        int d = sc.nextInt();
        str = str.toLowerCase();

        String array1[] = new String[str.length() / d + 2];
        int count = 0;

        // split into chunks
        for (int i = 0; i < str.length(); i = i + d) {
            int i2 = i;
            String curValue = "";

            for (int j = 0; j < d && i2 < str.length(); j++) {
                curValue = curValue + str.charAt(i2);
                i2++;
            }

            array1[count] = curValue;
            count++;
        }

        int maxCout = 0;

        // count 'a' in each chunk
        for (int i = 0; i < count; i++) {

            String arrayWords = array1[i];
            if (arrayWords == null) continue; // safety

            char array2[] = arrayWords.toCharArray();
            int curCount = 0;

            for (int j = 0; j < arrayWords.length(); j++) {
                if (array2[j] == 'a') {
                    curCount++;
                }
            }
            if (maxCout < curCount) {
                maxCout = curCount;
            }
        }
        System.out.println(maxCout);
    }
}



// bbbaaababa
// 3
// bbb → 0
// aaa → 3
// bab → 1
// a   → 1
// 3