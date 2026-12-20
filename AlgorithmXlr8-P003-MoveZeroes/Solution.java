import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] nums = new long[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextLong();

        // Write your solution here.
        // Print nums after moving all zeroes to the end, preserving the
        // relative order of the non-zero elements, space-separated.
        long[] numsResult = new long[n];
        Arrays.fill(numsResult,0);
        int count=0;
        for(int i=0;i<nums.length;i++) {
            if(nums[i] !=0) {
                numsResult[count] = nums[i];
                count++;
            }
        }
       
        System.out.println(Arrays.toString(numsResult));
    }
}
