import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print F(n).
        int memo[] = new int[n+1];
        Arrays.fill(memo,-1);
        System.out.print(fibo(memo,n));
    }

    public static int fibo(int[] memo,int n) {        
        if(n==0) return 0;
        if(n==1) return 1;
        if(memo[n] !=-1) return memo[n];
        memo[n] = fibo(memo, n-1)+fibo(memo,n-2);
        return memo[n];
    }
}
