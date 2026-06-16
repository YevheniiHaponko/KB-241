public class Task11 {
    public static int sum(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int s = 0;
        for (int x : arr) if (x % 2 == 0) s += x;
        return s;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(sum(arr));
    }
}
