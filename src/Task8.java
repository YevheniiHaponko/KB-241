import java.util.*;
public class Task8 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int sum=0,count=0;
        while(true){
            int x=sc.nextInt();
            if(x==0) break;
            sum+=x; count++;
        }
        System.out.println(sum/count);
    }
}
