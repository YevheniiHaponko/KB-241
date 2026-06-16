import java.util.*;
public class Task9 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble(), b=sc.nextDouble(), c=sc.nextDouble();
        double d=b*b-4*a*c;
        if(d<0) System.out.println("no roots");
        else if(d==0) System.out.println(-b/(2*a));
        else{
            double x1=(-b-Math.sqrt(d))/(2*a);
            double x2=(-b+Math.sqrt(d))/(2*a);
            System.out.println(x1+" "+x2);
        }
    }
}
