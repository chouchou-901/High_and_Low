
package highlowsurvival;

public class ShopManager {

    // ゲーム管理クラス
    private GameManager gameManager;

    // カート内の商品数
    private int cartFood = 0;
    private int cartWater = 0;
    private int cartMedicine = 0;

    // コンストラクタ
    public ShopManager(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    // カート内の商品数を取得
    public int getCartFood() {
        return cartFood;
    }

    public int getCartWater() {
        return cartWater;
    }

    public int getCartMedicine() {
        return cartMedicine;
    }

    // カートに商品を追加
    public void addFoodToCart() {
        cartFood++;
    }

    public void addWaterToCart() {
        cartWater++;
    }

    public void addMedicineToCart() {
        cartMedicine++;
    }

    // カートを空にする
    public void clearCart() {
        cartFood = 0;
        cartWater = 0;
        cartMedicine = 0;
    }

    // カートの合計金額
    public int getCartTotal() {
        return cartFood * gameManager.getFoodPrice()
             + cartWater * gameManager.getWaterPrice()
             + cartMedicine * gameManager.getMedicinePrice();
    }
    
    // カートの商品をまとめて購入
    public boolean purchase() {

        int total = getCartTotal();

        // 所持金が足りない場合は購入できない
        if (gameManager.getPlayer().getMoney() < total) {
            return false;
        }

        // 所持金を支払う
        if (!gameManager.getPlayer().spendMoney(total)) {
            return false;
        }

        // 購入した商品を所持品に追加
        gameManager.getPlayer().addPurchasedFood(cartFood);
        gameManager.getPlayer().addPurchasedWater(cartWater);
        gameManager.getPlayer().addPurchasedMedicine(cartMedicine);

        // 購入成功後、カートを空にする
        clearCart();

        return true;
    }
    
 // 盗みの成功率（％）
    public int getStealSuccessRate() {

        int day = gameManager.getDay();

        if (day < 10) {
            return 35;
        } else if (day < 20) {
            return 30;
        } else if (day < 30) {
            return 25;
        } else if (day < 50) {
            return 20;
        } else if (day < 70) {
            return 10;
        } else {
            return 5;
        }
    }

    public boolean steal(int product) {

        // 所持金が10円以上なら盗めない
        if (gameManager.getPlayer().getMoney() >= 10) {
            return false;
        }

        // アイテムごとに1日1回まで
        if (!gameManager.tryUseTheft(product)) {
            return false;
        }

        // 0～99の乱数で成功判定
        int randomNumber = (int)(Math.random() * 100);

        if (randomNumber < getStealSuccessRate()) {

            // 盗み成功
            if (product == 0) {
                gameManager.getPlayer().addStolenFood(1);
            } else if (product == 1) {
                gameManager.getPlayer().addStolenWater(1);
            } else if (product == 2) {
                gameManager.getPlayer().addStolenMedicine(1);
            } else {
                return false;
            }

            return true;

        } else {

            // 盗み失敗：商品の販売価格の1.5倍を罰金にする
            int fine = getProductPrice(product) * 3 / 2;

            int money = gameManager.getPlayer().getMoney();

            // 所持金で罰金を払える場合
            if (money >= fine) {
                gameManager.getPlayer().spendMoney(fine);

            } else {

                // 所持金をすべて没収
                gameManager.getPlayer().setMoney(0);

                // 払えなかった罰金
                int unpaidFine = fine - money;

                // 商品に応じてステータス最大値を減少
                int reduction = unpaidFine / 100 * 5;

                if (product == 0) {
                    gameManager.getPlayer().reduceMaxHunger(reduction);
                } else if (product == 1) {
                    gameManager.getPlayer().reduceMaxHydration(reduction);
                } else if (product == 2) {
                    gameManager.getPlayer().reduceMaxHealth(reduction);
                }
            }

            return false;
        }
    }

    // 商品の現在価格を取得
    private int getProductPrice(int product) {

        if (product == 0) {
            return gameManager.getFoodPrice();
        } else if (product == 1) {
            return gameManager.getWaterPrice();
        } else if (product == 2) {
            return gameManager.getMedicinePrice();
        }

        return 0;
    }
    
    // 盗品を売却
    public boolean sell(int product) {

        // 所持金が10円以上なら売却できない
        if (gameManager.getPlayer().getMoney() >= 10) {
            return false;
        }

        // 食糧を売却
        if (product == 0) {
            if (!gameManager.getPlayer().sellStolenFood()) {
                return false;
            }

            gameManager.getPlayer().addMoney(gameManager.getFoodPrice());
            return true;
        }

        // 水を売却
        else if (product == 1) {
            if (!gameManager.getPlayer().sellStolenWater()) {
                return false;
            }

            gameManager.getPlayer().addMoney(gameManager.getWaterPrice());
            return true;
        }

        // 薬を売却
        else if (product == 2) {
            if (!gameManager.getPlayer().sellStolenMedicine()) {
                return false;
            }

            gameManager.getPlayer().addMoney(gameManager.getMedicinePrice());
            return true;
        }

        return false;
    }
}
