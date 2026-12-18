
package highlowsurvival;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ShopPanel extends JPanel {

    private GameManager gameManager;
    private ShopManager shopManager;

    private JLabel moneyLabel;
    private JLabel foodLabel;
    private JLabel waterLabel;
    private JLabel medicineLabel;
    private JLabel totalLabel;
    private JLabel cartFoodLabel;
    private JLabel cartWaterLabel;
    private JLabel cartMedicineLabel;
    private JLabel stolenFoodLabel;
    private JLabel stolenWaterLabel;
    private JLabel stolenMedicineLabel;
    private JPanel theftPanel;
    private JLabel stealRateLabel;
    private Runnable statusAction;
    private JButton sellFoodButton;
    private JButton sellWaterButton;
    private JButton sellMedicineButton;
    private JLabel healthStatusLabel;
    private JLabel hungerStatusLabel;
    private JLabel hydrationStatusLabel;
    private JLabel foodCountLabel;
    private JLabel waterCountLabel;
    private JLabel medicineCountLabel;

    public ShopPanel(GameManager gameManager, Runnable statusAction) {
        this.gameManager = gameManager;
        this.statusAction = statusAction;

        shopManager = new ShopManager(gameManager);
        
        // 盗み機能のパネル
        theftPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        theftPanel.setBackground(Color.WHITE);
        theftPanel.setBorder(
                BorderFactory.createTitledBorder("盗み"));
        // 盗みの成功率
        stealRateLabel = new JLabel(
                "成功率：" + shopManager.getStealSuccessRate() + "%",
                SwingConstants.CENTER);

        theftPanel.add(stealRateLabel);

        JPanel theftButtonPanel = new JPanel(new GridLayout(1, 3, 5, 5));

        JButton stealFoodButton = new JButton("食糧を盗む");
        JButton stealWaterButton = new JButton("水を盗む");
        JButton stealMedicineButton = new JButton("薬を盗む");

        theftButtonPanel.add(stealFoodButton);
        theftButtonPanel.add(stealWaterButton);
        theftButtonPanel.add(stealMedicineButton);

        theftPanel.add(theftButtonPanel);
        
     // 盗品の売却ボタン
        JPanel sellButtonPanel = new JPanel(new GridLayout(1, 3, 5, 5));

        sellFoodButton = new JButton("食糧を売る");
        sellWaterButton = new JButton("水を売る");
        sellMedicineButton = new JButton("薬を売る");

        sellButtonPanel.add(sellFoodButton);
        sellButtonPanel.add(sellWaterButton);
        sellButtonPanel.add(sellMedicineButton);

        theftPanel.add(sellButtonPanel);

        // 食糧を売却
        sellFoodButton.addActionListener(e -> {
            sellItem(0);
        });

        // 水を売却
        sellWaterButton.addActionListener(e -> {
            sellItem(1);
        });

        // 薬を売却
        sellMedicineButton.addActionListener(e -> {
            sellItem(2);
        });
        
        // 食糧を盗む
        stealFoodButton.addActionListener(e -> {
            stealItem(0);
        });

        // 水を盗む
        stealWaterButton.addActionListener(e -> {
            stealItem(1);
        });

        // 薬を盗む
        stealMedicineButton.addActionListener(e -> {
            stealItem(2);
        });

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(240, 240, 240));

        // 上部の情報表示
        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        topPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(
                "SHOP",
                SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        moneyLabel = new JLabel(
                "所持金：" + gameManager.getPlayer().getMoney() + "円",
                SwingConstants.CENTER);

        topPanel.add(titleLabel);
        topPanel.add(moneyLabel);

        // 商品一覧
        JPanel productPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        productPanel.setBackground(Color.WHITE);
        productPanel.setBorder(
                BorderFactory.createTitledBorder("商品一覧"));

        // 食糧
        foodLabel = new JLabel(
                "<html><center>食糧<br>" +
                gameManager.getFoodPrice() + "円</center></html>",
                SwingConstants.CENTER);

        // 水
        waterLabel = new JLabel(
                "<html><center>水<br>" +
                gameManager.getWaterPrice() + "円</center></html>",
                SwingConstants.CENTER);

        // 薬
        medicineLabel = new JLabel(
                "<html><center>薬<br>" +
                gameManager.getMedicinePrice() + "円</center></html>",
                SwingConstants.CENTER);

        // 商品の文字サイズ
        foodLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        waterLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        medicineLabel.setFont(new Font("SansSerif", Font.BOLD, 22));

        productPanel.add(foodLabel);
        productPanel.add(waterLabel);
        productPanel.add(medicineLabel);
        
        // 食糧をクリックしたらカートに追加
        foodLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        foodLabel.setOpaque(true);
        foodLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                shopManager.addFoodToCart();
                updateCartDisplay();
            }
        });

        // 水をクリックしたらカートに追加
        waterLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        waterLabel.setOpaque(true);
        waterLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                shopManager.addWaterToCart();
                updateCartDisplay();
            }
        });

        // 薬をクリックしたらカートに追加
        medicineLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        medicineLabel.setOpaque(true);
        medicineLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                shopManager.addMedicineToCart();
                updateCartDisplay();
            }
        });

        // カート
        JPanel cartPanel = new JPanel(new GridLayout(7, 1));
        cartPanel.setBackground(Color.WHITE);
        cartPanel.setBorder(
                BorderFactory.createTitledBorder("カート"));

        JLabel cartTitleLabel = new JLabel(
                "カートの中身",
                SwingConstants.CENTER);
        
        cartFoodLabel = new JLabel("食糧：0個", SwingConstants.CENTER);
        cartWaterLabel = new JLabel("水：0個", SwingConstants.CENTER);
        cartMedicineLabel = new JLabel("薬：0個", SwingConstants.CENTER);

        totalLabel = new JLabel(
                "合計：0円",
                SwingConstants.CENTER);
        
     // カートをリセットするボタン
        JButton resetButton = new JButton("カートをリセット");

        resetButton.addActionListener(e -> {
            shopManager.clearCart();
            updateCartDisplay();
        });

        // 購入ボタン
        JButton purchaseButton = new JButton("購入する");

        purchaseButton.addActionListener(e -> {

            if (shopManager.getCartTotal() == 0) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "商品をカートに入れてください。");
                return;
            }

            if (shopManager.purchase()) {

                updateCartDisplay();
                updateStatusDisplay();

                moneyLabel.setText(
                        "所持金：" +
                        gameManager.getPlayer().getMoney() + "円");

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "購入しました！");
            } else {

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "所持金が足りません。");
            }
        });
        
        cartPanel.add(cartTitleLabel);
        cartPanel.add(cartFoodLabel);
        cartPanel.add(cartWaterLabel);
        cartPanel.add(cartMedicineLabel);
        cartPanel.add(totalLabel);
        cartPanel.add(resetButton);
        cartPanel.add(purchaseButton);
        
     // ステータス表示パネル
        JPanel statusPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        statusPanel.setBackground(Color.WHITE);
        statusPanel.setBorder(
                BorderFactory.createTitledBorder("ステータス"));

        healthStatusLabel = new JLabel("", SwingConstants.CENTER);
        hungerStatusLabel = new JLabel("", SwingConstants.CENTER);
        hydrationStatusLabel = new JLabel("", SwingConstants.CENTER);
        stolenFoodLabel = new JLabel("", SwingConstants.CENTER);
        stolenWaterLabel = new JLabel("", SwingConstants.CENTER);
        stolenMedicineLabel = new JLabel("", SwingConstants.CENTER);

        healthStatusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        hungerStatusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        hydrationStatusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        statusPanel.add(hungerStatusLabel);
        statusPanel.add(hydrationStatusLabel);
        statusPanel.add(healthStatusLabel);
        
     // 所持品表示パネル
        JPanel itemPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        itemPanel.setBackground(Color.WHITE);
        itemPanel.setBorder(
                BorderFactory.createTitledBorder("所持品"));

        foodCountLabel = new JLabel("", SwingConstants.CENTER);
        waterCountLabel = new JLabel("", SwingConstants.CENTER);
        medicineCountLabel = new JLabel("", SwingConstants.CENTER);

        foodCountLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        waterCountLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        medicineCountLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        itemPanel.add(foodCountLabel);
        itemPanel.add(waterCountLabel);
        itemPanel.add(medicineCountLabel);
        itemPanel.add(stolenFoodLabel);
        itemPanel.add(stolenWaterLabel);
        itemPanel.add(stolenMedicineLabel);

        // ステータスを表示
        updateStatusDisplay();
        
        // 商品一覧とカートをまとめるパネル
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        centerPanel.add(productPanel);
        centerPanel.add(cartPanel);

        // 画面に配置
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
     // ステータスと所持品をまとめるパネル
        JPanel rightPanel = new JPanel(new GridLayout(2, 1, 5, 10));
        rightPanel.setBackground(Color.WHITE);

        rightPanel.add(statusPanel);
        rightPanel.add(itemPanel);

        add(rightPanel, BorderLayout.EAST);

        // 購入完了ボタン
        JButton finishButton = new JButton("購入完了");

        finishButton.addActionListener(e -> {
            statusAction.run();
        });

        add(finishButton, BorderLayout.SOUTH);
        
        // 所持金が10円未満の場合だけ盗み機能を表示
        add(theftPanel, BorderLayout.WEST);
        theftPanel.setVisible(false);
    }
    
    // カート内の商品数と合計金額を更新
    private void updateCartDisplay() {

        cartFoodLabel.setText(
                "食糧：" + shopManager.getCartFood() + "個");

        cartWaterLabel.setText(
                "水：" + shopManager.getCartWater() + "個");

        cartMedicineLabel.setText(
                "薬：" + shopManager.getCartMedicine() + "個");
       
        totalLabel.setText(
                "合計：" + shopManager.getCartTotal() + "円");
    }
    
 // 盗みを実行する
    private void stealItem(int product) {

        // 所持金が10円以上なら実行しない
        if (gameManager.getPlayer().getMoney() >= 10) {
            return;
        }

        // すでに盗んだアイテムか確認
        if (gameManager.isTheftUsedToday(product)) {

            String itemName = "";

            if (product == 0) {
                itemName = "食糧";
            } else if (product == 1) {
                itemName = "水";
            } else if (product == 2) {
                itemName = "薬";
            }

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "このアイテムはもう盗めない！");
            return;
        }

     // 盗む前の最大ステータスを記録
        int beforeHealth = gameManager.getPlayer().getMaxHealth();
        int beforeHunger = gameManager.getPlayer().getMaxHunger();
        int beforeHydration = gameManager.getPlayer().getMaxHydration();

        // 盗みの成功判定
        boolean success = shopManager.steal(product);

        // 結果を表示
        if (success) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "盗み成功！");

        } else {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "盗み失敗！");

            String message = "";

            // 最大体力の減少を確認
            if (gameManager.getPlayer().getMaxHealth() < beforeHealth) {
                message += "最大体力が"
                        + (beforeHealth - gameManager.getPlayer().getMaxHealth())
                        + "減少した！\n";
            }

            // 最大空腹度の減少を確認
            if (gameManager.getPlayer().getMaxHunger() < beforeHunger) {
                message += "最大空腹度が"
                        + (beforeHunger - gameManager.getPlayer().getMaxHunger())
                        + "減少した！\n";
            }

            // 最大水分量の減少を確認
            if (gameManager.getPlayer().getMaxHydration() < beforeHydration) {
                message += "最大水分量が"
                        + (beforeHydration - gameManager.getPlayer().getMaxHydration())
                        + "減少した！\n";
            }

            // 最大ステータスが減少していた場合だけ表示
            if (!message.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        message,
                        "罰則",
                        javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        }

        // 所持金表示を更新
        moneyLabel.setText(
                "所持金：" +
                gameManager.getPlayer().getMoney() + "円");

        updateTheftPanel();
        updateStatusDisplay();
    }
    
 // 盗品を売却する
    private void sellItem(int product) {

        // 所持金が10円以上なら売却できない
        if (gameManager.getPlayer().getMoney() >= 10) {
            return;
        }

        // 売却処理
        boolean success = shopManager.sell(product);

        if (success) {

            String itemName = "";

            if (product == 0) {
                itemName = "食糧";
            } else if (product == 1) {
                itemName = "水";
            } else if (product == 2) {
                itemName = "薬";
            }

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    itemName + "を売却した！");
        } else {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "売却できる盗品がありません！");
        }

        // 所持金表示を更新
        moneyLabel.setText(
                "所持金：" +
                gameManager.getPlayer().getMoney() + "円");

        updateTheftPanel();
        updateStatusDisplay();
    }
    
    // 盗みパネルの表示を更新
    public void updateTheftPanel() {

        boolean canSteal =
                gameManager.getPlayer().getMoney() < 10;

        theftPanel.setVisible(canSteal);
        stealRateLabel.setText(
                "成功率：" + shopManager.getStealSuccessRate() + "%");

        revalidate();
        repaint();
    }
    
 // ステータスと所持品の表示を更新
    public void updateStatusDisplay() {

        Player player = gameManager.getPlayer();
        
     // 所持金
        moneyLabel.setText("所持金：" + player.getMoney() + "円");

        // ステータス
        healthStatusLabel.setText(
                "体力：" + player.getHealth()
                + " / " + player.getMaxHealth());

        hungerStatusLabel.setText(
                "空腹度：" + player.getHunger()
                + " / " + player.getMaxHunger());

        hydrationStatusLabel.setText(
                "水分量：" + player.getHydration()
                + " / " + player.getMaxHydration());

        // 所持品
        foodCountLabel.setText("食糧：" + player.getFood() + "個");
        waterCountLabel.setText("水：" + player.getWater() + "個");
        medicineCountLabel.setText("薬：" + player.getMedicine() + "個");
        stolenFoodLabel.setText("盗品（食糧）：" + player.getStolenFood() + "個");
        stolenWaterLabel.setText("盗品（水）：" + player.getStolenWater() + "個");
        stolenMedicineLabel.setText("盗品（薬）：" + player.getStolenMedicine() + "個");
    }
}
