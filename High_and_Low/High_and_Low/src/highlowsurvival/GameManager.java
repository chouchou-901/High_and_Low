
package highlowsurvival;

import java.util.Random;

public class GameManager {

    private Player player;
    private Random random;

    // 現在の日数
    private int day = 1;

    // HIGH＆LOWの収支
    private int dailyHighLowIncome = 0;

    // 今日のショップ価格
    private int foodPrice = 300;
    private int waterPrice = 100;
    private int medicinePrice = 500;

    // イベント情報
    private String eventMessage = "";

    // ゲーム状態
    private boolean gameOver = false;
    private boolean gameClear = false;
    
    // 今日、各アイテムを盗んだか
    private boolean foodTheftUsedToday = false;
    private boolean waterTheftUsedToday = false;
    private boolean medicineTheftUsedToday = false;

    public GameManager() {
        player = new Player();
        random = new Random();
    }

    public Player getPlayer() {
        return player;
    }

    public int getDay() {
        return day;
    }

    public int getDailyHighLowIncome() {
        return dailyHighLowIncome;
    }

    public void addHighLowIncome(int amount) {
        dailyHighLowIncome += amount;
    }

    public int getFoodPrice() {
        return foodPrice;
    }

    public int getWaterPrice() {
        return waterPrice;
    }

    public int getMedicinePrice() {
        return medicinePrice;
    }

    public String getEventMessage() {
        return eventMessage;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isGameClear() {
        return gameClear;
    }

    // 1日の開始処理
    public void startDay() {

        foodPrice = 300;
        waterPrice = 100;
        medicinePrice = 500;

        dailyHighLowIncome = 0;
        eventMessage = "";

        if (day == 1) {
            eventMessage = "サバイバル生活が始まる。最低限の物資が支給された。";
            return;
        }

        // 7の付く日
        if (day % 10 == 7 || day == 77) {
            eventMessage = "特別な日！HIGH＆LOWの倍率が上昇する。";
            return;
        }

        // イベント発生判定（50%）
        if (random.nextInt(100) >= 50) {
            eventMessage = "今日は特にイベントは発生しなかった。";
            return;
        }

        // イベント種類を決定
        int event = random.nextInt(100);

        if (event < 50) {
            priceEvent(true);
        } else if (event < 85) {
            priceEvent(false);
        } else if (event < 90) {
            supplyEvent();
        } else if (event < 95) {
            moneyEvent();
        } else {
            medicineEvent();
        }
    }
    
    // アイテムごとに1日1回まで盗める
    public boolean tryUseTheft(int product) {

        if (product == 0) {
            if (foodTheftUsedToday) {
                return false;
            }
            foodTheftUsedToday = true;
            return true;

        } else if (product == 1) {
            if (waterTheftUsedToday) {
                return false;
            }
            waterTheftUsedToday = true;
            return true;

        } else if (product == 2) {
            if (medicineTheftUsedToday) {
                return false;
            }
            medicineTheftUsedToday = true;
            return true;
        }

        return false;
    }
    
 // アイテムが今日すでに盗まれているか確認
    public boolean isTheftUsedToday(int product) {

        if (product == 0) {
            return foodTheftUsedToday;
        } else if (product == 1) {
            return waterTheftUsedToday;
        } else if (product == 2) {
            return medicineTheftUsedToday;
        }

        return false;
    }

    // 価格変動イベント
    private void priceEvent(boolean increase) {

        int change = random.nextInt(11) + 10;

        int product = random.nextInt(3);

        String productName;

        if (product == 0) {
            foodPrice = changePrice(300, change, increase);
            productName = "食糧";
        } else if (product == 1) {
            waterPrice = changePrice(100, change, increase);
            productName = "水";
        } else {
            medicinePrice = changePrice(500, change, increase);
            productName = "薬";
        }

        if (increase) {
            eventMessage = productName + "の価格が" + change + "%上昇した！";
        } else {
            eventMessage = productName + "の価格が" + change + "%下落した！";
        }
    }

    private int changePrice(int basePrice, int percent, boolean increase) {

        if (increase) {
            return (int) Math.round(basePrice * (1 + percent / 100.0));
        } else {
            return (int) Math.round(basePrice * (1 - percent / 100.0));
        }
    }

    // 物資発見イベント
    private void supplyEvent() {
        int product = random.nextInt(3);
        int amount = random.nextInt(3) + 1;

        if (product == 0) {
            player.addFoundFood(amount);
            eventMessage = "食糧を" + amount + "個発見した！";
        } else if (product == 1) {
            player.addFoundWater(amount);
            eventMessage = "水を" + amount + "個発見した！";
        } else {
            player.addFoundMedicine(amount);
            eventMessage = "薬を" + amount + "個発見した！";
        }
    }

    // 大金発見イベント
    private void moneyEvent() {
        int amount = random.nextInt(1501) + 500;
        player.addMoney(amount);
        eventMessage = amount + "円を発見した！";
    }

    // 薬発見イベント
    private void medicineEvent() {
        player.addFoundMedicine(1);
        eventMessage = "薬を1個発見した！";
    }

    // 1日の終了処理
    public void endDay() {

        player.applyDayEndChanges();

        if (player.isGameOver()) {
            gameOver = true;
        }
    }

    // 翌日へ進む
    public void nextDay() {

        if (gameOver) {
            return;
        }

        if (day >= 100) {
            gameClear = true;
            return;
        }

        day++;

        foodTheftUsedToday = false;
        waterTheftUsedToday = false;
        medicineTheftUsedToday = false;

        startDay();
    }

    // ゲームの初期化
    public void resetGame() {

        player = new Player();

        day = 1;
        dailyHighLowIncome = 0;
        foodPrice = 300;
        waterPrice = 100;
        medicinePrice = 500;

        gameOver = false;
        gameClear = false;

        startDay();
    }
}
