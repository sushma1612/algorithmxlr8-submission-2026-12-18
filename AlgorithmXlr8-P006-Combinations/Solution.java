import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
    
       List<Integer> current = new ArrayList<>();
       List<List<Integer>> result = new ArrayList<>();
       backtrack(n, 1,current, result, k);
       System.out.print(result);
    }
    static void backtrack(int n, int start, List<Integer> current, List<List<Integer>> result, int k) {
        if(current.size()==k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=start;i<=n;i++) {
            current.add(i);
            backtrack(n,i+1,current,result,k);
            current.remove(current.size()-1);
        }
    }
}
