import java.util.ArrayList;
import java.util.Arrays;

public class WarehouseStockAuditor {

    public static boolean isValidInventory(int[][] stock) {

        if (stock == null || stock.length == 0) {
            return false;
        }

        if (stock[0] == null || stock[0].length == 0) {
            return false;
        }

        for (int i = 0; i < stock.length; i++) {

            if (stock[i] == null) {
                return false;
            }

            if (stock[0].length != stock[i].length) {
                return false;
            }

            for (int j = 0; j < stock[0].length; j++) {
                if (stock[i][j] < 0) {
                    return false;
                }
            }
        }

        return true;

    }

    public static int[] getTotalStockPerProduct(int[][] stock) {

        int[] productAcrossAllWarehouse = new int[stock[0].length];

        for (int j = 0; j < stock[0].length; j++) {
            int totalProduct = 0;
            for (int i = 0; i < stock.length; i++) {
                totalProduct += stock[i][j];
            }

            productAcrossAllWarehouse[j] = totalProduct;
        }

        return productAcrossAllWarehouse;

    }

    public static ArrayList<Integer> findLowStockProducts(int[][] stock, int threshold) {
        int[] totalStock = getTotalStockPerProduct(stock);
        ArrayList<Integer> lowStockProduct = new ArrayList<>();

        for (int i = 0; i < totalStock.length; i++) {
            if (totalStock[i] < threshold) {
                lowStockProduct.add(i);
            }
        }

        return lowStockProduct;

    }

    public static int findBusiestWarehouse(int[][] stock) {
        int busiestWarehouseIndex = -1;
        int maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < stock.length; i++) {
            int totalNumberOfProduct = 0;

            for (int j = 0; j < stock[i].length; j++) {
                totalNumberOfProduct += stock[i][j];
            }

            if (totalNumberOfProduct > maxProduct) {
                maxProduct = totalNumberOfProduct;
                busiestWarehouseIndex = i;
            }

        }

        return busiestWarehouseIndex;

    }

    public static void runAudit(String scenario, int[][] stock, int threshold) {

        System.out.println("=== " + scenario + " ===");
        
        if (!isValidInventory(stock)) {
            System.out.println("InValid Inventory Data");
            return;
        }

        System.out.println(); // For Space

        System.out.println("Total Stock Per Product " + Arrays.toString(getTotalStockPerProduct(stock)));
        System.out.println("Low Stock Products " + findLowStockProducts(stock, threshold));
        System.out.println("Busiest Warehouse " + findBusiestWarehouse(stock));

    }

    public static void main(String[] args) {

        int[][] normalStock = {
                { 10, 4, 20 },
                { 8, 5, 15 }
        };

        int[][] tieStock = {
                { 10, 15 },
                { 12, 13 },
                { 5, 5 }
        };

        int[][] negativeStock = {
                { 10, 20, 30 },
                { 5, -2, 15 }
        };

        int threshold = 30;

        runAudit("Normal case Scenario ", normalStock, threshold);
        runAudit("Tie Breaker Case Scenario", tieStock, threshold);
        runAudit("Negetive Case Scenario", negativeStock, threshold);

    }
}
