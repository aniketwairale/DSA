package Recursion;

public class Sum {
    public static int sum(int[] arr, int left){
        if(left >= arr.length) return 0;
        int sum = arr[left] + sum(arr, left+1);
        return sum;
    }

    public static void main(String[] args) {
        Sum solution = new Sum();
        int[] arr = {1, 2, 3, 4, 5};
        int result = Sum.sum(arr, 0);
        System.out.println(result);

    }
}
