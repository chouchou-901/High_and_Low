package highlowsurvival;

public class Player {

    private int money = 500;
    private int health = 100;

    private int food = 2;
    private int water = 2;
    private int medicine = 0;

    // 所持金
    public int getMoney() {
        return money;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public boolean useMoney(int amount) {
        if (money >= amount) {
            money -= amount;
            return true;
        }
        return false;
    }

    // 体力
    public int getHealth() {
        return health;
    }

    public void addHealth(int amount) {
        health += amount;

        if (health > 100) {
            health = 100;
        }
    }

    public void damageHealth(int amount) {
        health -= amount;

        if (health < 0) {
            health = 0;
        }
    }

    // アイテム
    public int getFood() {
        return food;
    }

    public int getWater() {
        return water;
    }

    public int getMedicine() {
        return medicine;
    }

    public void addFood(int amount) {
        food += amount;
    }

    public void addWater(int amount) {
        water += amount;
    }

    public void addMedicine(int amount) {
        medicine += amount;
    }

    public boolean consumeFood() {
        if (food > 0) {
            food--;
            return true;
        }
        return false;
    }

    public boolean consumeWater() {
        if (water > 0) {
            water--;
            return true;
        }
        return false;
    }

    public boolean useMedicine() {
        if (medicine > 0) {
            medicine--;
            addHealth(30);
            return true;
        }
        return false;
    }
}
