import java.util.Scanner;

public class ReverseWordsSentence {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter sentance  ");
        String s=sc.nextLine();
        String array[]=s.split(" ");
        for(int i=array.length-1;i>=0;i--){
            System.out.print(array[i]+" ");
        }
    }
}
