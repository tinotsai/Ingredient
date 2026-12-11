import java.util.ArrayList;

// 實作 Stocker，集中管理 Shop 的食材庫存與每項食材的缺貨差額。
// Shop 決定打烊時機和備料份數，StockManager 依照傳入的份數更新庫存。
public class StockManager implements Stocker {
    // 每筆食材各自保存目前庫存和缺貨份數。
    private final ArrayList<Ingredient> ingredients = new ArrayList<>();

    // 登記編號未重複的食材。
    @Override
    public boolean addIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            throw new IllegalArgumentException("食材不能是 null");
        }
        if (findIngredient(ingredient.getId()) != null) {
            return false;
        }

        ingredients.add(ingredient);
        return true;
    }

    // 篩出編號相符的食材，取第一筆。找不到時回傳 null。
    @Override
    public Ingredient findIngredient(String id) {
        return ingredients.stream()
                .filter(ingredient -> ingredient.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 找到指定食材後，請 Ingredient 檢查並加上隔天需要的備料份數。
    @Override
    public boolean addStockForNextDay(String id, int amount) {
        Ingredient ingredient = findIngredient(id);
        if (ingredient == null) {
            return false;
        }

        ingredient.addQuantity(amount);
        return true;
    }

    // 找到食材後，由 Ingredient 扣除庫存或記錄缺貨差額。
    @Override
    public boolean deductStock(String id, int amount) {
        Ingredient ingredient = findIngredient(id);
        if (ingredient == null) {
            return false;
        }

        return ingredient.deductQuantity(amount);
    }

    // 從 Ingredient 讀取目前庫存，查無食材時回傳 -1。
    @Override
    public int getRemainingQuantity(String id) {
        Ingredient ingredient = findIngredient(id);
        if (ingredient == null) {
            return -1;
        }
        return ingredient.getQuantity();
    }

    // 從 Ingredient 讀取不足份數，查無食材時回傳 -1。
    @Override
    public int getShortageQuantity(String id) {
        Ingredient ingredient = findIngredient(id);
        if (ingredient == null) {
            return -1;
        }
        return ingredient.getShortageQuantity();
    }
}
