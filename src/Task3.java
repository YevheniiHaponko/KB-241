import java.util.*;
public class Task3 {
    static final int password = 1234;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        System.out.println(p == password ? "Hello, Agent" : "Access denied");
    }
}
