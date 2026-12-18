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

public class StatusPanel extends JPanel {

    private GameManager gameManager;

    private JLabel moneyLabel;
    private JLabel hungerLabel;
    private JLabel hydrationLabel;
    private JLabel healthLabel;

    private JLabel foodLabel;
    private JLabel waterLabel;
    private JLabel medicineLabel;
    private JLabel stolenFoodLabel;
    private JLabel stolenWaterLabel;
    private JLabel stolenMedicineLabel;

    private int selectedItem = -1;
    private Runnable nextDayAction;
    private JButton foodButton;
    private JButton waterButton;
    private JButton medicineButton;

    public StatusPanel(GameManager gameManager, Runnable backAction, Runnable nextDayAction) {

        this.gameManager = gameManager;
        this.nextDayAction = nextDayAction;
        System.out.println("StatusPanel作成時の処理：" + nextDayAction);

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 上部：所持金
        moneyLabel = new JLabel("", SwingConstants.LEFT);
        moneyLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(moneyLabel, BorderLayout.NORTH);

        // 中央：ステータスと所持品
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        JPanel statusPanel = new JPanel();

        statusPanel.setBorder(BorderFactory.createTitledBorder("ステータス"));

        hungerLabel = new JLabel();
        hydrationLabel = new JLabel();
        healthLabel = new JLabel();

        statusPanel.add(hungerLabel);
        statusPanel.add(hydrationLabel);
        statusPanel.add(healthLabel);

        JPanel itemPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        itemPanel.setBorder(BorderFactory.createTitledBorder("所持品"));

        foodLabel = new JLabel();
        waterLabel = new JLabel();
        medicineLabel = new JLabel();
        stolenFoodLabel = new JLabel();
        stolenWaterLabel = new JLabel();
        stolenMedicineLabel = new JLabel();

        itemPanel.add(foodLabel);
        itemPanel.add(waterLabel);
        itemPanel.add(medicineLabel);
        itemPanel.add(stolenFoodLabel);
        itemPanel.add(stolenWaterLabel);
        itemPanel.add(stolenMedicineLabel);

        centerPanel.add(statusPanel);
        centerPanel.add(itemPanel);

        add(centerPanel, BorderLayout.CENTER);

        // 下部：アイテム選択と使用
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        JPanel selectPanel = new JPanel(new GridLayout(1, 3, 5, 5));

        foodButton = new JButton("食料を選択");
        waterButton = new JButton("水を選択");
        medicineButton = new JButton("薬を選択");

        foodButton.addActionListener(e -> {
            selectedItem = 0;
            updateSelectionDisplay();
        });

        waterButton.addActionListener(e -> {
            selectedItem = 1;
            updateSelectionDisplay();
        });

        medicineButton.addActionListener(e -> {
            selectedItem = 2;
            updateSelectionDisplay();
        });

        selectPanel.add(foodButton);
        selectPanel.add(waterButton);
        selectPanel.add(medicineButton);

        JButton useButton = new JButton("使う");

        useButton.addActionListener(e -> useItem());

        bottomPanel.add(selectPanel);

        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 10, 5));
        actionPanel.add(useButton);
        
        // 翌日へ進むボタン
        JButton nextDayButton = new JButton("翌日へ進む");

        nextDayButton.addActionListener(e -> {
            this.nextDayAction.run();
        });

        actionPanel.add(nextDayButton);
        bottomPanel.add(actionPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        updateDisplay();
    }

    public void updateDisplay() {

        Player player = gameManager.getPlayer();

        moneyLabel.setText("所持金：" + player.getMoney() + "円");

        hungerLabel.setText(
            "空腹度：" + player.getHunger() + " / " + player.getMaxHunger()
        );

        hydrationLabel.setText(
            "水分量：" + player.getHydration() + " / " + player.getMaxHydration()
        );

        healthLabel.setText(
            "体力：" + player.getHealth() + " / " + player.getMaxHealth()
        );

        foodLabel.setText("食料：" + player.getFood() + "個");
        waterLabel.setText("水：" + player.getWater() + "個");
        medicineLabel.setText("薬：" + player.getMedicine() + "個");
        stolenFoodLabel.setText("盗品（食糧）：" + player.getStolenFood() + "個");
        stolenWaterLabel.setText("盗品（水）：" + player.getStolenWater() + "個");
        stolenMedicineLabel.setText("盗品（薬）：" + player.getStolenMedicine() + "個");
    }
    
    private void updateSelectionDisplay() {

        Color normalColor = null;
        Color selectedColor = new Color(180, 220, 255);

        foodButton.setBackground(normalColor);
        waterButton.setBackground(normalColor);
        medicineButton.setBackground(normalColor);

        if (selectedItem == 0) {
            foodButton.setBackground(selectedColor);
        } else if (selectedItem == 1) {
            waterButton.setBackground(selectedColor);
        } else if (selectedItem == 2) {
            medicineButton.setBackground(selectedColor);
        }
    }

    private void useItem() {

        Player player = gameManager.getPlayer();

        boolean success = false;

        if (selectedItem == 0) {
            success = player.useFood();

            if (success) {
                player.changeHunger(30);
            }

        } else if (selectedItem == 1) {
            success = player.useWater();

            if (success) {
                player.changeHydration(30);
            }

        } else if (selectedItem == 2) {
            success = player.useMedicine();

            if (success) {
                player.changeHealth(30);
            }
        }

        if (!success) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "アイテムが選択されていないか、所持数がありません。"
            );
            return;
        }

        selectedItem = -1;
        updateDisplay();
        updateSelectionDisplay();
    }
    
    // 翌日へ進む処理を設定
    public void setNextDayAction(Runnable nextDayAction) {
        System.out.println("翌日処理を上書きします：" + nextDayAction);
        this.nextDayAction = nextDayAction;
    }
}