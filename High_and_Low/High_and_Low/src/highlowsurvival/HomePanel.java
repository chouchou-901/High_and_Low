package highlowsurvival;

import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class HomePanel extends JPanel {

    private Player player;

    private JLabel dayLabel;
    private JLabel moneyLabel;
    private JLabel healthLabel;
    private JLabel foodLabel;
    private JLabel waterLabel;
    private JLabel medicineLabel;

    public HomePanel(Player player) {
        this.player = player;

        setLayout(new GridLayout(7, 1, 10, 10));

        dayLabel = new JLabel("DAY 1", SwingConstants.CENTER);
        moneyLabel = new JLabel("", SwingConstants.CENTER);
        healthLabel = new JLabel("", SwingConstants.CENTER);
        foodLabel = new JLabel("", SwingConstants.CENTER);
        waterLabel = new JLabel("", SwingConstants.CENTER);
        medicineLabel = new JLabel("", SwingConstants.CENTER);

        dayLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        add(dayLabel);
        add(moneyLabel);
        add(healthLabel);
        add(foodLabel);
        add(waterLabel);
        add(medicineLabel);

        updateDisplay();
    }

    public void updateDisplay() {
        moneyLabel.setText("所持金：" + player.getMoney() + "円");
        healthLabel.setText("体力：" + player.getHealth() + " / 100");
        foodLabel.setText("食料：" + player.getFood() + "個");
        waterLabel.setText("水：" + player.getWater() + "個");
        medicineLabel.setText("薬：" + player.getMedicine() + "個");
    }
}
