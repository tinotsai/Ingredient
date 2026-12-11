// 存放單一食材的基本資料與目前庫存，庫存以整數份計算。
public class Ingredient {
    private final String id;   // StockManager 用這個編號查詢食材。
    private final String name; // 提供給店長辨識食材的名稱。
    private int quantity;      // 使用或備料後更新的剩餘份數。
    private int shortageQuantity = 0; // 最近一次扣庫存不足的份數。

    // 建立一筆食材資料。id 是編號，name 是名稱，quantity 是初始份數。
    // 編號和名稱必須有內容，初始份數至少為 0，否則會拋出 IllegalArgumentException。
    public Ingredient(String id, String name, int quantity) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("食材編號不能為空白");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("食材名稱不能為空白");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("初始份數不能小於 0");
        }

        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    // 回傳食材編號。
    public String getId() {
        return id;
    }

    // 回傳食材名稱。
    public String getName() {
        return name;
    }

    // 回傳目前剩餘的庫存份數。
    public int getQuantity() {
        return quantity;
    }

    // 供同一套庫存模組讀取缺貨差額。
    int getShortageQuantity() {
        return shortageQuantity;
    }

    // 庫存為 0 時回傳 true，還有庫存時回傳 false。
    public boolean isEmpty() {
        return quantity == 0;
    }

    // amount 是要扣除的份數。庫存足夠時扣除並回傳 true。
    // 庫存不足時保留原有份數，記下差額並回傳 false。
    // amount 小於或等於 0 時會拋出 IllegalArgumentException。
    public boolean deductQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("扣除份數必須大於 0");
        }
        if (amount > quantity) {
            shortageQuantity = amount - quantity;
            return false;
        }

        quantity -= amount;
        shortageQuantity = 0; // 扣除成功後清除上次的缺貨差額。
        return true;
    }

    // 將 amount 份加到目前庫存。amount 小於或等於 0，或加總會超過 int 上限時，
    // 會拋出 IllegalArgumentException。
    public void addQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("增加份數必須大於 0");
        }

        // 先算還能增加多少，避免相加時超過 int 上限。
        if (amount > Integer.MAX_VALUE - quantity) {
            throw new IllegalArgumentException("增加後的份數超過上限");
        }

        quantity += amount;
    }
}
