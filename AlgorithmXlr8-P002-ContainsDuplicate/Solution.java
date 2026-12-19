import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] nums = new long[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextLong();

        // Write your solution here.
        // Print "true" if any value appears at least twice, otherwise "false".
        HashSet<Long> hset = new HashSet<>();
        for(int i=0;i<nums.length;i++) {
            if(hset.contains(nums[i])) {
                System.out.print("true");
                return;
            }else {
                hset.add(nums[i]);
            }
        }
        System.out.print("false"); 
    }
}
