import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long target = sc.nextLong();
        long[] nums = new long[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextLong();

        // Write your solution here.
        // Print the two indices (space-separated) whose values sum to target.
        int low = 0, high = nums.length-1;
        HashMap<Long,Integer> hmap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long diff = target - nums[i];
            if(hmap.containsKey(diff)) {
                int[] ans = {hmap.get(diff), i};
                System.out.println(Arrays.toString(ans));
                return;
            } else {
                hmap.put(nums[i],i);
            }
            
        }
    }
}
