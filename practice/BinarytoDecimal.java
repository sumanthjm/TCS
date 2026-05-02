import java.util.Scanner;
public class BinarytoDecimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a binary number ");
        String b=sc.next();
        int decimal=0;
        char array1[]=b.toCharArray();
        for(int i=0;i<b.length();i++){
            int val=Character.getNumericValue(array1[i]);
            if (val==1) {
                decimal=decimal+(int)Math.pow(2,array1.length-1-i);
            }
        }
        System.out.println(decimal);
    }
}
