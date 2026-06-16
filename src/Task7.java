import java.util.*;
public class Task7 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int max=Integer.MIN_VALUE;
        while(true){
            int x=sc.nextInt();
            if(x==0) break;
            if(x>max) max=x;
        }
        System.out.println(max);
    }
}
