import java.util.Scanner;

public class VowelsConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter letters: ");
        String n=sc.nextLine();
        int vovle=0;
        int consonent=0;
        n.toLowerCase();
        for(int i=0;i<=n.length()-1;i++){
            int ch=n.charAt(i);
            if ("aeiou".indexOf(ch)!=-1) {
                vovle++;
            }
            else{
                consonent++;
            }
        }
        System.out.println("Vovels :"+vovle);
        System.out.println("Consonent :"+consonent);
    }
}
