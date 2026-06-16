public class Task10 {

    public static int max(int[] arr){
        int m = arr[0];
        for(int x : arr){
            if(x > m) m = x;
        }
        return m;
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 9, 2};
        System.out.println(max(arr));
    }
}