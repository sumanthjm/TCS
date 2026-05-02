import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CountSunday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String day = sc.next();
        int n = sc.nextInt();

        // map days
        Map<String, Integer> map = new HashMap<>();
        map.put("sun", 0);
        map.put("mon", 1);
        map.put("tue", 2);
        map.put("wed", 3);
        map.put("thu", 4);
        map.put("fri", 5);
        map.put("sat", 6);

        int start = map.get(day);

        // days to first Sunday
        int daysToSunday = (7 - start) % 7;

        int count = 0;

        if (daysToSunday < n) {
            count = 1 + (n - daysToSunday - 1) / 7;
        }

        System.out.println(count);
    }
}
    
// 👉 We need to find:

// When the first Sunday occurs
// Then count how many Sundays fit in n days