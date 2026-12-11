package Recursion;

public class CheckPrime {
    public static boolean checkPrime(int num){
        // 0 and 1 are not prime numbers
        if(num <= 1) return false;

        // Call the helper function to check prime
        return prime(num, 2);
    }
    public static boolean prime(int num, int x){

        if(x > Math.sqrt(num)) return true;

        // Found a divisor, so the number is not prime
        if(num%x == 0) return false;

        // Recursive Call with the next divisor
        return prime(num, x+1);
    }

    public static void main(String[] args) {
        int n = 17;
        System.out.println(checkPrime(n));
    }
}
