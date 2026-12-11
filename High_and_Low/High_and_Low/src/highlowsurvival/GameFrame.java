package highlowsurvival;

import javax.swing.JFrame;

public class GameFrame extends JFrame {

    private Player player;

    public GameFrame() {
        setTitle("HIGH & LOW SURVIVAL");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        player = new Player();

        HomePanel homePanel = new HomePanel(player);
        add(homePanel);
    }
}