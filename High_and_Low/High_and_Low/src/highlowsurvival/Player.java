
package highlowsurvival;

public class Player {

    // 所持金
    private int money = 500;

    // ステータスの現在値
    private int hunger = 100;
    private int hydration = 100;
    private int health = 100;

    // ステータスの最大値
    private int maxHunger = 100;
    private int maxHydration = 100;
    private int maxHealth = 100;

    // 購入したアイテム
    private int purchasedFood = 1;
    private int purchasedWater = 1;
    private int purchasedMedicine = 1;

    // 発見したアイテム
    private int foundFood = 0;
    private int foundWater = 0;
    private int foundMedicine = 0;

    // 盗んだアイテム
    private int stolenFood = 0;
    private int stolenWater = 0;
    private int stolenMedicine = 0;

    // 所持金
    public int getMoney() {
        return money;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public void setMoney(int amount) {
        money = Math.max(0, amount);
    }

    public boolean spendMoney(int amount) {
        if (amount < 0 || money < amount) {
            return false;
        }

        money -= amount;
        return true;
    }

    // ステータスの現在値
    public int getHunger() {
        return hunger;
    }

    public int getHydration() {
        return hydration;
    }

    public int getHealth() {
        return health;
    }

    // ステータスの最大値
    public int getMaxHunger() {
        return maxHunger;
    }

    public int getMaxHydration() {
        return maxHydration;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    // ステータスの変更
    public void changeHunger(int amount) {
        hunger = Math.max(0, Math.min(maxHunger, hunger + amount));
    }

    public void changeHydration(int amount) {
        hydration = Math.max(0, Math.min(maxHydration, hydration + amount));
    }

    public void changeHealth(int amount) {
        health = Math.max(0, Math.min(maxHealth, health + amount));
    }

    // 罰金による最大値の減少
    public void reduceMaxHunger(int amount) {
        maxHunger = Math.max(0, maxHunger - amount);
        hunger = Math.min(hunger, maxHunger);
    }

    public void reduceMaxHydration(int amount) {
        maxHydration = Math.max(0, maxHydration - amount);
        hydration = Math.min(hydration, maxHydration);
    }

    public void reduceMaxHealth(int amount) {
        maxHealth = Math.max(0, maxHealth - amount);
        health = Math.min(health, maxHealth);
    }

    // 1日の終了時のステータス変化
    public void applyDayEndChanges() {

        changeHunger(-10);
        changeHydration(-15);

        if (hunger + hydration < 40 || hunger == 0 || hydration == 0) {
            changeHealth(-10);
        }
    }

    // アイテムの合計所持数
    public int getFood() {
        return purchasedFood + foundFood + stolenFood;
    }

    public int getWater() {
        return purchasedWater + foundWater + stolenWater;
    }

    public int getMedicine() {
        return purchasedMedicine + foundMedicine + stolenMedicine;
    }

    // 盗品の所持数
    public int getStolenFood() {
        return stolenFood;
    }

    public int getStolenWater() {
        return stolenWater;
    }

    public int getStolenMedicine() {
        return stolenMedicine;
    }

    // 購入したアイテムを追加
    public void addPurchasedFood(int amount) {
        purchasedFood += amount;
    }

    public void addPurchasedWater(int amount) {
        purchasedWater += amount;
    }

    public void addPurchasedMedicine(int amount) {
        purchasedMedicine += amount;
    }

    // 発見したアイテムを追加
    public void addFoundFood(int amount) {
        foundFood += amount;
    }

    public void addFoundWater(int amount) {
        foundWater += amount;
    }

    public void addFoundMedicine(int amount) {
        foundMedicine += amount;
    }

    // 盗んだアイテムを追加
    public void addStolenFood(int amount) {
        stolenFood += amount;
    }

    public void addStolenWater(int amount) {
        stolenWater += amount;
    }

    public void addStolenMedicine(int amount) {
        stolenMedicine += amount;
    }

    // 盗品を売却
    public boolean sellStolenFood() {
        if (stolenFood <= 0) {
            return false;
        }

        stolenFood--;
        return true;
    }

    public boolean sellStolenWater() {
        if (stolenWater <= 0) {
            return false;
        }

        stolenWater--;
        return true;
    }

    public boolean sellStolenMedicine() {
        if (stolenMedicine <= 0) {
            return false;
        }

        stolenMedicine--;
        return true;
    }

    // ゲームオーバー判定
    public boolean isGameOver() {
        return health <= 0;
    }
    
    // 食料を1個消費
    public boolean useFood() {

        if (purchasedFood > 0) {
            purchasedFood--;
        } else if (foundFood > 0) {
            foundFood--;
        } else if (stolenFood > 0) {
            stolenFood--;
        } else {
            return false;
        }

        return true;
    }

    // 水を1個消費
    public boolean useWater() {

        if (purchasedWater > 0) {
            purchasedWater--;
        } else if (foundWater > 0) {
            foundWater--;
        } else if (stolenWater > 0) {
            stolenWater--;
        } else {
            return false;
        }

        return true;
    }

    // 薬を1個消費
    public boolean useMedicine() {

        if (purchasedMedicine > 0) {
            purchasedMedicine--;
        } else if (foundMedicine > 0) {
            foundMedicine--;
        } else if (stolenMedicine > 0) {
            stolenMedicine--;
        } else {
            return false;
        }

        return true;
    }
}
