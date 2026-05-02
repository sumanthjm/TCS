import java.util.Scanner;

public class RemoveAllSpaces {
    public static void main(String[] args) {
        System.out.println("Enter sentance :");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine().trim();
        s=s.replaceAll(" ","");
        System.out.println(s);
    }
}
