import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.*;

public class MainGUI {
    //Private Instance Variables
    private JFrame fMain;
    private JLabel title;
    private JButton btnNewGame;
    private JButton btnContinue;
    private JButton btnSettings;
    private JButton btnQuit;
    private final GameSettings settings = new GameSettings();
    private GameEngine currentGame;

    // MainGUI Constructor
    public MainGUI(){
        initFrame();
        initComponents();
        initListeners();
        fMain.setVisible(true);
    }

    // Instantiate Frame and Adjust Display Size
    private void initFrame(){
        fMain = new JFrame();
	    fMain.setSize(900, 650);
        fMain.setLayout(null);
        fMain.setTitle("BlackJack");
        fMain.setLocationRelativeTo(null);
        fMain.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        fMain.setResizable(false);
    }

    // Instantiate Components
    private void initComponents(){
        // Instantiate Title and Buttons
        title = new JLabel("Blackjack");
        btnNewGame = new JButton("New Game");
        btnContinue = new JButton("Continue");
        btnSettings = new JButton("Settings");
        btnQuit = new JButton("Quit");
        fMain.add(title);
        fMain.add(btnNewGame);
        fMain.add(btnContinue);
        fMain.add(btnSettings);
        fMain.add(btnQuit);

        //Set Bounds 
        title.setBounds(250, 50, 400, 60);
        btnNewGame.setBounds(340, 200, 220, 45);
        btnContinue.setBounds(340, 265, 220, 45);
        btnSettings.setBounds(340, 330, 220, 45);
        btnQuit.setBounds(340, 395, 220, 45);

        //Set Alignment 
        title.setHorizontalAlignment(SwingConstants.CENTER);

        //Adjust Font of Title
        title.setFont(new Font("SansSerif", Font.BOLD, 36));
    }

    //Initialize Action Listeners
    private void initListeners(){
        // Add Quit Button Functionality 
        btnQuit.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                fMain.dispose();
				System.exit(0);
			}
		});

        // Add New Game Button Functionality 
        btnNewGame.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                if(currentGame != null && !currentGame.isGameOver()){
                    int choice = JOptionPane.showConfirmDialog(fMain, "Existing game in progress. Start a new game anyway?", "New Game", JOptionPane.YES_NO_OPTION);
                    
                    if(choice != JOptionPane.YES_OPTION){
                        return;
                    }
                }
                currentGame = new GameEngine(settings);
                openGame();
			}
		});

        // Add Continue Button Functionality 
        btnContinue.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                openGame();
			}
		});

        // Add Settings Button Functionality 
        btnSettings.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fMain.setVisible(false);
                new SettingsGUI(fMain, settings);
            }   
        });

        // grey out continue
        fMain.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
                btnContinue.setEnabled(currentGame != null && !currentGame.isGameOver());
			}
		});
    }

    private void openGame() {
        fMain.setVisible(false);
        new GameGUI(fMain, currentGame);
    }
}