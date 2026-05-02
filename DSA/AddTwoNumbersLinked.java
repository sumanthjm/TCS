import java.util.LinkedList;
import java.util.Scanner;

public class AddTwoNumbersLinked {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a size for linklist");
        int n=sc.nextInt();
        LinkedList l=new LinkedList<>();
        System.out.println("Enter linklist Elements");
        String add1="";
        String add2="";
        for(int i=0;i<n;i++){
            l.add(sc.nextInt());
            add1=add1+l.get(i);
        }

        int n2=sc.nextInt();
        LinkedList l2=new LinkedList<>();
        System.out.println("Enter linklist Elements");
        for(int i=0;i<n2;i++){
            l2.add(sc.nextInt());
            add2=add2+l2.get(i);
        }
       
        int sum= Integer.parseInt(add1)+Integer.parseInt(add2);
        String final1=Integer.toString(sum);
        char []f=final1.toCharArray();
        for(int i=n-1;i>=0;i--){
            System.out.print(f[i]+" ");
        }
    }
}
