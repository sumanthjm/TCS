import java.util.Arrays;
import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        System.out.println("Enter sentance :");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine().trim();
        String []array1=s.split(" ");
        System.out.println(Arrays.toString(array1));
        if (!s.isEmpty()) {
            System.out.println("NO of Words :"+array1.length);
        }
        else{
            System.out.println("NO of Words :0");
        }
    }
}
