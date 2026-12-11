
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

public class HighLowPanel extends JPanel {

    private GameManager gameManager;
    private HighLowManager highLowManager;

    private JLabel dayLabel;
    private JLabel moneyLabel;
    private JLabel timeLabel;

    private JLabel currentCardLabel;
    private JLabel nextCardLabel;

    private JLabel highMultiplierLabel;
    private JLabel lowMultiplierLabel;
    private JLabel betLabel;
    private int bet = 0;
    private JPanel cardListPanel;
    private java.util.List<JLabel> cardLabels;

    public HighLowPanel(GameManager gameManager) {

        this.gameManager = gameManager;
        highLowManager = new HighLowManager();
        cardLabels = new java.util.ArrayList<>();

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(240, 240, 240));

        // 上部の情報表示
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JButton statusButton = new JButton("ステータス");

        JPanel infoPanel = new JPanel(new GridLayout(1, 3));
        infoPanel.setBackground(Color.WHITE);

        dayLabel = new JLabel(
                "DAY " + gameManager.getDay(),
                SwingConstants.CENTER);

        moneyLabel = new JLabel(
                "所持金：" + gameManager.getPlayer().getMoney() + "円",
                SwingConstants.CENTER);

        timeLabel = new JLabel("10:00", SwingConstants.CENTER);

        infoPanel.add(dayLabel);
        infoPanel.add(moneyLabel);
        infoPanel.add(timeLabel);

        JButton nextButton = new JButton("次へ");

        topPanel.add(statusButton, BorderLayout.WEST);
        topPanel.add(infoPanel, BorderLayout.CENTER);
        topPanel.add(nextButton, BorderLayout.EAST);

        // 左側のカード一覧
     // 左側のカード一覧
        cardListPanel = new JPanel(new GridLayout(13, 4, 2, 2));
        cardListPanel.setBackground(Color.WHITE);
        cardListPanel.setBorder(
                BorderFactory.createTitledBorder("カード一覧"));

        for (Card card : highLowManager.getAllCards()) {

            JLabel label = new JLabel(
                    card.getDisplayName(),
                    SwingConstants.CENTER);

            label.setFont(new Font("SansSerif", Font.BOLD, 14));

            if (card.getSuit().equals("♥") ||
                    card.getSuit().equals("♦")) {
                label.setForeground(Color.RED);
            } else {
                label.setForeground(Color.BLACK);
            }

            label.setOpaque(true);
            label.setBackground(Color.WHITE);

            cardLabels.add(label);
            cardListPanel.add(label);
        }

        // 中央のカード表示
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 30, 10));
        centerPanel.setBackground(new Color(240, 240, 240));

        currentCardLabel = new JLabel(
                highLowManager.getCurrentCard().getDisplayName(),
                SwingConstants.CENTER);

        currentCardLabel.setFont(
                new Font("SansSerif", Font.BOLD, 60));
        String suit = highLowManager.getCurrentCard().getSuit();

        if (suit.equals("♥") || suit.equals("♦")) {
            currentCardLabel.setForeground(Color.RED);
        } else {
            currentCardLabel.setForeground(Color.BLACK);
        }

        currentCardLabel.setOpaque(true);
        currentCardLabel.setBackground(Color.WHITE);
        currentCardLabel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2));

        nextCardLabel = new JLabel(
                "？",
                SwingConstants.CENTER);

        nextCardLabel.setFont(
                new Font("SansSerif", Font.BOLD, 60));

        nextCardLabel.setOpaque(true);
        nextCardLabel.setBackground(Color.WHITE);
        nextCardLabel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2));

        centerPanel.add(currentCardLabel);
        centerPanel.add(nextCardLabel);

        // 下部の操作パネル
        JPanel controlPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        controlPanel.setBackground(Color.WHITE);

        JPanel predictionPanel = new JPanel(new GridLayout(1, 2, 10, 5));
        predictionPanel.setBackground(Color.WHITE);

        JButton highButton = new JButton("HIGH");
        JButton lowButton = new JButton("LOW");

        highButton.setFont(
                new Font("SansSerif", Font.BOLD, 24));

        lowButton.setFont(
                new Font("SansSerif", Font.BOLD, 24));

        highMultiplierLabel = new JLabel(
                "倍率：",
                SwingConstants.CENTER);

        lowMultiplierLabel = new JLabel(
                "倍率：",
                SwingConstants.CENTER);

        JPanel highPanel = new JPanel(new GridLayout(2, 1));
        highPanel.add(highButton);
        highPanel.add(highMultiplierLabel);

        JPanel lowPanel = new JPanel(new GridLayout(2, 1));
        lowPanel.add(lowButton);
        lowPanel.add(lowMultiplierLabel);

        predictionPanel.add(highPanel);
        predictionPanel.add(lowPanel);

        JPanel betPanel = new JPanel();
        betPanel.setBackground(Color.WHITE);

        JButton betDownButton = new JButton("BET -10");
        JButton betUpButton = new JButton("BET +10");

        betLabel = new JLabel("BET：0円");
        betLabel.setFont(
                new Font("SansSerif", Font.BOLD, 20));

     // BETを10円減らす
        betDownButton.addActionListener(e -> {
            if (bet >= 10) {
                bet -= 10;
            }
            updateBetLabel();
        });

        // BETを10円増やす
        betUpButton.addActionListener(e -> {
            int money = gameManager.getPlayer().getMoney();

            if (bet + 10 <= money) {
                bet += 10;
            } else {
                bet = money;
            }

            updateBetLabel();
        });
        
        betPanel.add(betDownButton);
        betPanel.add(betLabel);
        betPanel.add(betUpButton);

        controlPanel.add(predictionPanel);
        controlPanel.add(betPanel);

        // 画面に配置
        add(topPanel, BorderLayout.NORTH);
        add(cardListPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }

    // カード一覧のラベルを作成
    private JLabel createSuitLabel(String text, Color color) {

        JLabel label = new JLabel(
                text,
                SwingConstants.CENTER);

        label.setFont(
                new Font("SansSerif", Font.BOLD, 18));

        label.setForeground(color);

        return label;
    }
    
    // 使用済みカードの表示を更新
    private void updateCardList() {

        java.util.List<Card> allCards = highLowManager.getAllCards();

        for (int i = 0; i < allCards.size(); i++) {

            Card card = allCards.get(i);
            JLabel label = cardLabels.get(i);

            if (highLowManager.isDrawn(card)) {
                label.setForeground(Color.LIGHT_GRAY);
            } else {
                if (card.getSuit().equals("♥") ||
                        card.getSuit().equals("♦")) {
                    label.setForeground(Color.RED);
                } else {
                    label.setForeground(Color.BLACK);
                }
            }
        }
    }
    
    // BET金額の表示を更新
    private void updateBetLabel() {
        betLabel.setText("BET：" + bet + "円");
    }
}
