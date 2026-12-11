package highlowsurvival;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class GameFrame extends JFrame {

    private GameManager gameManager;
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

        mainPanel.add(homePanel, "HOME");
        
        JPanel eventPanel = new JPanel();
        eventPanel.add(new javax.swing.JLabel("DAY 1"));

        mainPanel.add(eventPanel, "EVENT");

        add(mainPanel);

        // 最初はタイトル画面を表示
        cardLayout.show(mainPanel, "HOME");
    }
}