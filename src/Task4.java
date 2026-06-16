import java.util.*;
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        if(n < 0){ System.out.println("Invalid count"); return; }
        if(n == 0){ System.out.println("No strangers"); return; }
        for(int i=0;i<n;i++){
            System.out.println("Hello, " + sc.nextLine());
        }
    }
}
