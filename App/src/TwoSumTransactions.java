import java.util.*;

public class TwoSumTransactions {
    private Map<Integer, List<Integer>> amountMap = new HashMap<>();

    public void addTransaction(int id, int amount) {
        amountMap.computeIfAbsent(amount, k -> new ArrayList<>()).add(id);
    }

    public List<List<Integer>> findTwoSum(int target) {
        List<List<Integer>> res = new ArrayList<>();
        for (int a : amountMap.keySet()) {
            int b = target - a;
            if (amountMap.containsKey(b)) {
                for (int i : amountMap.get(a)) {
                    for (int j : amountMap.get(b)) {
                        if (i != j) res.add(Arrays.asList(i, j));
                    }
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        TwoSumTransactions ts = new TwoSumTransactions();
        ts.addTransaction(1, 500);
        ts.addTransaction(2, 300);
        ts.addTransaction(3, 200);
        System.out.println(ts.findTwoSum(500)); // [[2,3],[3,2]]
    }
}