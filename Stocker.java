// 定義 Shop 可以透過 StockManager 使用的食材庫存操作。
public interface Stocker {
    // 登記 ingredient 這筆食材和它的初始庫存。
    // 成功時回傳 true，編號重複時回傳 false。傳入 null 時會拋出 IllegalArgumentException。
    boolean addIngredient(Ingredient ingredient);

    // 依食材編號 id 查詢，找到就回傳食材物件，找不到就回傳 null。
    Ingredient findIngredient(String id);

    // 打烊後，Shop 可以依食材編號 id 增加 amount 份供隔天使用。
    // 店長選擇沿用庫存時，直接略過這項操作。
    // 成功時回傳 true，查無編號時回傳 false。
    // 找到食材後，若 amount 小於或等於 0，或加總會超過 int 上限，就拋出 IllegalArgumentException。
    boolean addStockForNextDay(String id, int amount);

    // 依食材編號 id 扣除 amount 份。成功時回傳 true，查無編號或庫存不足時回傳 false。
    // 庫存不足時保留原庫存並記下差額。找到食材後，若 amount 小於或等於 0，就拋出 IllegalArgumentException。
    boolean deductStock(String id, int amount);

    // 依食材編號 id 回傳目前剩餘份數，供店長打烊後參考。查無編號時回傳 -1。
    int getRemainingQuantity(String id);

    // 依食材編號 id 回傳最近一次扣庫存的不足份數。
    // 尚未扣除或最近一次扣除成功時回傳 0，查無編號時回傳 -1。
    int getShortageQuantity(String id);
}
