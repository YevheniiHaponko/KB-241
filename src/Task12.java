public class Task12 {
    public static boolean[] getSumCheckArray(int[] arr){
        boolean[] r=new boolean[arr.length];
        r[0]=r[1]=false;
        for(int i=2;i<arr.length;i++)
            r[i]=arr[i]==arr[i-1]+arr[i-2];
        return r;
    }
    public static void main(String[] args) {
        int[] arr = {1, -1, 0, 4, 6, 10, 15, 25};
        System.out.println(java.util.Arrays.toString(getSumCheckArray(arr)));
    }
}
