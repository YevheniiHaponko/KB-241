import java.util.*;
public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int h = (s / 3600) % 24;
        int m = (s % 3600) / 60;
        int sec = s % 60;
        System.out.printf("%d:%02d:%02d%n", h, m, sec);
    }
}
