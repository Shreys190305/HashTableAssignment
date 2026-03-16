import java.util.*;

public class FlashSaleInventoryManager {
    private Map<String, Integer> stockMap = new HashMap<>();
    private Map<String, Queue<Integer>> waitingList = new HashMap<>();

    public FlashSaleInventoryManager() {
        stockMap.put("IPHONE15_256GB", 5);
    }

    public String checkStock(String productId) {
        return stockMap.getOrDefault(productId, 0) + " units available";
    }

    public String purchaseItem(String productId, int userId) {
        int stock = stockMap.getOrDefault(productId, 0);
        if (stock > 0) {
            stockMap.put(productId, stock - 1);
            return "Success, " + (stock - 1) + " units remaining";
        } else {
            waitingList.computeIfAbsent(productId, k -> new LinkedList<>()).add(userId);
            return "Added to waiting list, position #" + waitingList.get(productId).size();
        }
    }

    public static void main(String[] args) {
        FlashSaleInventoryManager manager = new FlashSaleInventoryManager();
        System.out.println(manager.checkStock("IPHONE15_256GB"));
        System.out.println(manager.purchaseItem("IPHONE15_256GB", 12345));
        System.out.println(manager.purchaseItem("IPHONE15_256GB", 67890));
        System.out.println(manager.purchaseItem("IPHONE15_256GB", 99999));
    }
}