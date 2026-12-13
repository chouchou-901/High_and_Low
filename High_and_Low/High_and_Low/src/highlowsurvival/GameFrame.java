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

        // タイトル画面
        HomePanel homePanel = new HomePanel(() -> {
            cardLayout.show(mainPanel, "EVENT");
        });

        InitialPanel initialPanel = new InitialPanel(gameManager, () -> {
            cardLayout.show(mainPanel, "HIGHLOW");
        });

        StatusPanel statusPanel = new StatusPanel(gameManager, () -> {
            cardLayout.show(mainPanel, "HIGHLOW");
        }, () -> {});

        ShopPanel shopPanel = new ShopPanel(gameManager, () -> {
            statusPanel.updateDisplay();
            cardLayout.show(mainPanel, "STATUS");
        });

        HighLowPanel highLowPanel = new HighLowPanel(gameManager, () -> {
            shopPanel.updateTheftPanel();
            cardLayout.show(mainPanel, "SHOP");
        }, () -> {
            statusPanel.updateDisplay();
            cardLayout.show(mainPanel, "STATUS");
        });

        // 翌日へ進む処理を設定
        statusPanel.setNextDayAction(() -> {

            System.out.println("本来の翌日処理が実行された");

            // 1日の終了処理
            gameManager.endDay();
            System.out.println("本来の翌日処理が実行された");
            System.out.println("② 1日の終了処理完了");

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
            System.out.println("③ 日付更新完了 DAY " + gameManager.getDay());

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
            System.out.println("④ イベント画面へ移動");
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