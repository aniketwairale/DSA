package Recursion;

public class SumOfN {
    public static int SumOfNumber(int n){
        if(n==0) return 0;
        return n + SumOfNumber(n-1);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(SumOfNumber(n));
    }
}
