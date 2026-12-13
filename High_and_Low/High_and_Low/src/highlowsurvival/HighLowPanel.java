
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
	private Runnable shopAction;
	private HighLowManager highLowManager;

    private JLabel dayLabel;
    private JLabel moneyLabel;
    private JLabel timeLabel;
    private int currentMinutes = 10 * 60;
    private boolean businessClosed = false;

    private JLabel currentCardLabel;
    private JLabel nextCardLabel;

    private JLabel highMultiplierLabel;
    private JLabel lowMultiplierLabel;
    private JLabel betLabel;
    private int bet = 0;
    private JPanel cardListPanel;
    private java.util.List<JLabel> cardLabels;

    public HighLowPanel(GameManager gameManager, Runnable shopAction, Runnable statusAction) {

        this.gameManager = gameManager;
        this.shopAction = shopAction;
        highLowManager = new HighLowManager();
        cardLabels = new java.util.ArrayList<>();

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(240, 240, 240));

        // 上部の情報表示
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JButton statusButton = new JButton("ステータス");
        statusButton.addActionListener(e -> statusAction.run());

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
        
     // HIGHボタン
        highButton.addActionListener(e -> {
            playHighLow(true);
        });

        // LOWボタン
        lowButton.addActionListener(e -> {
            playHighLow(false);
        });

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
        
        updateMultiplierLabels();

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
        	if (businessClosed) {
        	    return;
        	}
            if (bet >= 10) {
                bet -= 10;
            }
            advanceTime();
            updateBetLabel();
        });

        // BETを10円増やす
        betUpButton.addActionListener(e -> {
        	if (businessClosed) {
        	    return;
        	}
            int money = gameManager.getPlayer().getMoney();

            if (bet + 10 <= money) {
                bet += 10;
            } else {
                bet = money;
            }

            advanceTime();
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
    
    // 時刻表示を更新
    private void updateTimeLabel() {

        int hour = currentMinutes / 60;
        int minute = currentMinutes % 60;

        timeLabel.setText(
                String.format("%02d:%02d", hour, minute));
    }
    
    // 時刻を10分進める
    private void advanceTime() {

        currentMinutes += 10;

        if (currentMinutes >= 18 * 60) {
            currentMinutes = 18 * 60;
            
            businessClosed = true;

            updateTimeLabel();

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "本日の営業は終了しました。",
                    "CLOSED",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);

            // ショップ画面へ移動
            shopAction.run();

            return;
        }

        updateTimeLabel();
    }
    
    // HIGH・LOWの倍率表示を更新
    private void updateMultiplierLabels() {

        double highMultiplier = highLowManager.getHighMultiplier();
        double lowMultiplier = highLowManager.getLowMultiplier();

        highMultiplierLabel.setText(
                "倍率：" + String.format("%.1f", highMultiplier) + "倍");

        lowMultiplierLabel.setText(
                "倍率：" + String.format("%.1f", lowMultiplier) + "倍");
    }
    
    // HIGH・LOWの予想処理
    private void playHighLow(boolean high) {
    	// 営業終了後は操作できない
    	if (businessClosed) {
    	    return;
    	}

    	// 時刻を10分進める
    	advanceTime();
    	
        // BETが10円未満なら予想できない
        if (bet < 10) {
            return;
        }

        // 山札が空なら予想できない
        if (highLowManager.isDeckEmpty()) {
            return;
        }

        // 予想前の倍率を取得
        double multiplier;

        if (high) {
            multiplier = highLowManager.getHighMultiplier();
        } else {
            multiplier = highLowManager.getLowMultiplier();
        }

        // カードを引いて勝敗判定
        boolean win = highLowManager.predict(high);

        // 引いたカードを取得
        Card drawnCard = highLowManager.getCurrentCard();

        // 配当と収支を計算
        int netIncome;

        if (win) {
            int payout = (int) Math.round(bet * multiplier);
            netIncome = payout - bet;
        } else {
            netIncome = -bet;
        }

        // 所持金と1日の収支を更新
        gameManager.getPlayer().addMoney(netIncome);
        gameManager.addHighLowIncome(netIncome);

        // 引いたカードを表示
        nextCardLabel.setText(
                "<html><center>" +
                (win ? "WIN！" : "LOSE！") +
                "<br>" + drawnCard.getDisplayName() +
                "</center></html>");

        // カードの色を設定
        if (drawnCard.getSuit().equals("♥") ||
                drawnCard.getSuit().equals("♦")) {
            nextCardLabel.setForeground(Color.RED);
        } else {
            nextCardLabel.setForeground(Color.BLACK);
        }

        // ボタンを一時的に無効化
        // 1秒後に次のカードへ進む
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {

            currentCardLabel.setText(drawnCard.getDisplayName());

            if (drawnCard.getSuit().equals("♥") ||
                    drawnCard.getSuit().equals("♦")) {
                currentCardLabel.setForeground(Color.RED);
            } else {
                currentCardLabel.setForeground(Color.BLACK);
            }

            nextCardLabel.setText("？");
            nextCardLabel.setForeground(Color.BLACK);

            // 所持金表示を更新
            moneyLabel.setText(
                    "所持金：" +
                    gameManager.getPlayer().getMoney() + "円");

            // BETが所持金を超えた場合は減額
            if (bet > gameManager.getPlayer().getMoney()) {
                bet = gameManager.getPlayer().getMoney();
            }

            updateBetLabel();
            updateMultiplierLabels();
            updateCardList();
        });

        timer.setRepeats(false);
        timer.start();
    }
    
    // 翌日の開始時に画面をリセット
    public void resetDay() {

        // 時刻を10:00に戻す
        currentMinutes = 10 * 60;
        businessClosed = false;

        // BETをリセット
        bet = 0;
        updateBetLabel();

        // カードを最初からやり直す
        highLowManager.reset();
        
        // 現在のカード表示を更新
        Card currentCard = highLowManager.getCurrentCard();
        currentCardLabel.setText(currentCard.getDisplayName());

        if (currentCard.getSuit().equals("♥") ||
                currentCard.getSuit().equals("♦")) {
            currentCardLabel.setForeground(Color.RED);
        } else {
            currentCardLabel.setForeground(Color.BLACK);
        }

        // 次のカード表示を初期化
        nextCardLabel.setText("？");
        nextCardLabel.setForeground(Color.BLACK);

        // 倍率とカード一覧を更新
        updateMultiplierLabels();
        updateCardList();

        // 日数と所持金を更新
        dayLabel.setText("DAY " + gameManager.getDay());

        moneyLabel.setText(
            "所持金：" + gameManager.getPlayer().getMoney() + "円"
        );

        // 時刻表示を更新
        updateTimeLabel();
    }
}
