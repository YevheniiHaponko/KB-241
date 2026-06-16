public class Task14 {
    public static void cycleSwap(int[] a){ cycleSwap(a,1); }
    public static void cycleSwap(int[] a,int shift){
        int n=a.length;
        shift%=n;
        int[] t=a.clone();
        for(int i=0;i<n;i++) a[(i+shift)%n]=t[i];
    }
    public static void main(String[] args) {
        int[] arr = {1,3,2,7,4};

        cycleSwap(arr);

        System.out.println(java.util.Arrays.toString(arr));
    }
}
