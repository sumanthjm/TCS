import java.util.Scanner;

public class RemoveDuplicatesfromString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        s.toLowerCase();
        int []array1=new int[150];
        for(int i=0;i<s.length();i++)
        {
            int index=s.charAt(i);
            array1[index]++;
        }
        for(int i=0;i<array1.length;i++)
        {
            if(array1[i]>=1){
                char result=(char)i;
                System.out.print(result);
            }
        }
    }
}
