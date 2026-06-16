import java.util.*;
public class Task13 {
    public static int[] removeLocalMaxima(int[] arr){
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            boolean local=i>0&&i<arr.length-1&&arr[i]>arr[i-1]&&arr[i]>arr[i+1];
            if(!local) list.add(arr[i]);
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
    public static void main(String[] args) {
        int[] arr = {18, 1, 3, 6, 7, -5};
        System.out.println(java.util.Arrays.toString(removeLocalMaxima(arr)));
    }
}
