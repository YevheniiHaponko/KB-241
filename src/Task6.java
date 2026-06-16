import java.util.*;
public class Task6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double bill=sc.nextDouble();
        int friends=sc.nextInt();
        if(bill<0){ System.out.println("Invalid bill"); return; }
        if(friends==0){ System.out.println("Invalid friends count"); return; }
        System.out.println((int)((bill*1.1)/friends));
    }
}
