
package highlowsurvival;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class InitialPanel extends JPanel {
	private GameManager gameManager;

	private JLabel dayLabel;
	private JLabel messageLabel;
	private JLabel moneyLabel;
	private JPanel itemPanel;

	public InitialPanel(GameManager gameManager, Runnable nextAction) {

		this.gameManager = gameManager;
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(245, 245, 245));

        dayLabel = new JLabel("", SwingConstants.CENTER);
        dayLabel.setFont(new Font("SansSerif", Font.BOLD, 36));

        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));

        itemPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        itemPanel.setBackground(new Color(245, 245, 245));

        JPanel moneyPanel = createItemLabel("所持金", gameManager.getPlayer().getMoney() + "円");
        moneyLabel = (JLabel) moneyPanel.getComponent(1);
        itemPanel.add(moneyPanel);
        itemPanel.add(createItemLabel("食糧・水・薬", "各1個"));
        itemPanel.add(createItemLabel("空腹・水分・体力", "各100"));

        JButton nextButton = new JButton("ゲーム開始");
        nextButton.setFont(new Font("SansSerif", Font.BOLD, 22));
        nextButton.addActionListener(e -> nextAction.run());

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(new Color(245, 245, 245));
        bottomPanel.add(itemPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(nextButton);

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(dayLabel, BorderLayout.NORTH);
        add(messageLabel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        updateDisplay();
    }

    private JPanel createItemLabel(String name, String value) {

        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        panel.add(nameLabel);
        panel.add(valueLabel);

        return panel;
    }
    
 // 画面表示を更新
    public void updateDisplay() {

        dayLabel.setText("DAY " + gameManager.getDay());

        messageLabel.setText(
            "<html><center>"
            + gameManager.getEventMessage()
            + "</center></html>"
        );

        moneyLabel.setText(gameManager.getPlayer().getMoney() + "円");

        // DAY 1だけ初期物資とステータスを表示
        itemPanel.setVisible(gameManager.getDay() == 1);
    }
}
