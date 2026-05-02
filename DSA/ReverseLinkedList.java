import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class ReverseLinkedList {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a size for linklist");
        int n=sc.nextInt();
        LinkedList l=new LinkedList<>();
        System.out.println("Enter linklist Elements");
        for(int i=0;i<n;i++){
            l.add(sc.nextInt());
        }
        for(int i=n-1;i>=0;i--){
            System.out.print(l.get(i)+" ");
        }
    }
}
