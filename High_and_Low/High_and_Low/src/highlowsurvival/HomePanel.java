
package highlowsurvival;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class HomePanel extends JPanel {

    public HomePanel(Runnable startAction) {

        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));

        // タイトル
        JLabel titleLabel = new JLabel(
            "HIGH & LOW SURVIVAL",
            SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 42));

        // サブタイトル
        JLabel subtitleLabel = new JLabel(
            "100 DAYS SURVIVAL",
            SwingConstants.CENTER
        );

        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));

        // タイトル部分
        JPanel titlePanel = new JPanel(new GridBagLayout());
        titlePanel.setBackground(new Color(245, 245, 245));

        JPanel titleContents = new JPanel();
        titleContents.setLayout(new BorderLayout(10, 10));
        titleContents.setBackground(new Color(245, 245, 245));

        titleContents.add(titleLabel, BorderLayout.CENTER);
        titleContents.add(subtitleLabel, BorderLayout.SOUTH);

        titlePanel.add(titleContents);

        // スタートボタン
        JButton startButton = new JButton("GAME START");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 24));
        startButton.setFocusPainted(false);

        startButton.addActionListener(e -> startAction.run());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(startButton);

        add(titlePanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
