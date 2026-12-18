package highlowsurvival;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class GameFrame extends JFrame {

    private GameManager gameManager;
    private Runnable shopAction;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public GameFrame() {

        setTitle("HIGH & LOW SURVIVAL");
        setSize(900, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ゲーム全体の管理
        gameManager = new GameManager();

        // 画面切り替えの準備
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        InitialPanel initialPanel = new InitialPanel(gameManager, () -> {
            cardLayout.show(mainPanel, "HIGHLOW");
        });

        StatusPanel[] statusPanelRef = new StatusPanel[1];
        ShopPanel shopPanel = new ShopPanel(gameManager, () -> {
            statusPanelRef[0].updateDisplay();
            cardLayout.show(mainPanel, "STATUS");
        });
        
        StatusPanel statusPanel = new StatusPanel(gameManager, () -> {
            shopPanel.updateStatusDisplay();
            cardLayout.show(mainPanel, "SHOP");
        }, () -> {});
        statusPanelRef[0] = statusPanel;

        HighLowPanel highLowPanel = new HighLowPanel(gameManager, () -> {
            shopPanel.updateTheftPanel();
            shopPanel.updateStatusDisplay();
            statusPanel.updateDisplay();
            cardLayout.show(mainPanel, "SHOP");
        });
        
        HomePanel homePanel = new HomePanel(() -> {
            gameManager.resetGame();
            highLowPanel.resetDay();
            initialPanel.updateDisplay();
            cardLayout.show(mainPanel, "EVENT");
        });

        // 翌日へ進む処理を設定
        statusPanel.setNextDayAction(() -> {

            // 1日の終了処理
            gameManager.endDay();

            // ゲームオーバー判定
            if (gameManager.isGameOver()) {
                javax.swing.JOptionPane.showMessageDialog(
                    mainPanel,
                    "体力が尽きた！ゲームオーバー！"
                );
                cardLayout.show(mainPanel, "HOME");
                return;
            }

            // 翌日へ進む
            gameManager.nextDay();

            // 100日目クリア判定
            if (gameManager.isGameClear()) {
                javax.swing.JOptionPane.showMessageDialog(
                    mainPanel,
                    "100日間のサバイバル達成！ゲームクリア！"
                );
                cardLayout.show(mainPanel, "HOME");
                return;
            }

            // HIGHLOW画面をリセット
            highLowPanel.resetDay();

            // 翌日のイベント画面へ
            initialPanel.updateDisplay();
            cardLayout.show(mainPanel, "EVENT");
        });
        
        mainPanel.add(shopPanel, "SHOP");
        mainPanel.add(statusPanel, "STATUS");

        mainPanel.add(homePanel, "HOME");
        mainPanel.add(initialPanel, "EVENT");
        mainPanel.add(highLowPanel, "HIGHLOW");

        add(mainPanel);

        // 最初はタイトル画面を表示
        cardLayout.show(mainPanel, "HOME");
    }
    
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new GameFrame().setVisible(true);
        });
    }
}