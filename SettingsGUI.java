import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class SettingsGUI {
    //Private Instance Variables
    private JFrame fSettings;
    private JFrame fMain;
    private GameSettings settings;
    private JLabel title;
    private JLabel lblRounds;
    private JLabel lblMinBet;
    private JLabel lblMaxBet;
    private JLabel lblDecks;
    private JTextField txtRounds;
    private JTextField txtMinBet;
    private JTextField txtMaxBet;
    private JTextField txtDecks;
    private JButton btnSave;
    private JButton btnBack;

    // SettingsGUI Constructor
    public SettingsGUI(JFrame fMain, GameSettings settings){
        this.fMain = fMain;
        this.settings = settings;
        initFrame();
        initComponents();
        initListeners();
        fSettings.setVisible(true);
    }

    // Instantiate Frame and Adjust Display Size
    private void initFrame(){
        fSettings = new JFrame();
	    fSettings.setSize(900, 650);
        fSettings.setLayout(null);
        fSettings.setTitle("Blackjack - Settings");
        fSettings.setLocationRelativeTo(null);
        fSettings.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        fSettings.setResizable(false);
    }

    // Instantiate Components
    private void initComponents(){
        // Instantiate Title and Buttons
        title = new JLabel("Settings");
        btnSave = new JButton("Save");
        btnBack = new JButton("Back");
        fSettings.add(title);
        fSettings.add(btnSave);
        fSettings.add(btnBack);

        // Instantiate Labels
        lblRounds = new JLabel("Rounds:");
        lblMinBet = new JLabel("Min Bet:");
        lblMaxBet = new JLabel("Max Bet:");
        lblDecks = new JLabel("Decks:");
        fSettings.add(lblRounds);
        fSettings.add(lblMinBet);
        fSettings.add(lblMaxBet);
        fSettings.add(lblDecks);

        // Instantiate Text Fields (with current values from GameSettings)
        txtRounds = new JTextField(String.valueOf(settings.getRounds()));
        txtMinBet = new JTextField(String.valueOf(settings.getMinBet()));
        txtMaxBet = new JTextField(String.valueOf(settings.getMaxBet()));
        txtDecks = new JTextField(String.valueOf(settings.getNumDecks()));
        fSettings.add(txtRounds);
        fSettings.add(txtMinBet);
        fSettings.add(txtMaxBet);
        fSettings.add(txtDecks);

        //Set Bounds 
        title.setBounds(250, 50, 400, 60);
        btnBack.setBounds(460, 420, 180, 45);
        btnSave.setBounds(260, 420, 180, 45);
        lblRounds.setBounds(260, 160, 180, 35);
        lblMinBet.setBounds(260, 215, 180, 35);
        lblMaxBet.setBounds(260, 270, 180, 35);
        lblDecks.setBounds(260, 325, 180, 35);
        txtRounds.setBounds(460, 160, 180, 35);
        txtMinBet.setBounds(460, 215, 180, 35);
        txtMaxBet.setBounds(460, 270, 180, 35);
        txtDecks.setBounds(460, 325, 180, 35);

        //Set Alignment 
        title.setHorizontalAlignment(SwingConstants.CENTER);

        //Adjust Font of Title
        title.setFont(new Font("SansSerif", Font.BOLD, 36));
    }

    //Initialize Action Listeners
    private void initListeners(){
        // Add Save Button Functionality 
        btnSave.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                try {
                    // Parse User Inputted Settings 
                    int rounds = Integer.parseInt(txtRounds.getText().trim());
                    int minBet = Integer.parseInt(txtMinBet.getText().trim());
                    int maxBet = Integer.parseInt(txtMaxBet.getText().trim());
                    int decks = Integer.parseInt(txtDecks.getText().trim());

                    // Validate Inputted Settings
                    if(rounds <= 0){
                        JOptionPane.showMessageDialog(fSettings, "Number of rounds has to be positive.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if(minBet <= 0){
                        JOptionPane.showMessageDialog(fSettings, "Minimum bet has to be positive.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if(maxBet <= 0){
                        JOptionPane.showMessageDialog(fSettings, "Maximum bet has to be positive.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if(decks <= 0){
                        JOptionPane.showMessageDialog(fSettings, "Number of decks has to be positive.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if(decks > 8){
                        JOptionPane.showMessageDialog(fSettings, "Number of decks cannot exceed 8.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if(maxBet < minBet){
                        JOptionPane.showMessageDialog(fSettings, "Minimum bet cannot exceed maximum bet.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Pass validated values to GameSettings
                    settings.setRounds(rounds);
                    settings.setMinBet(minBet);
                    settings.setMaxBet(maxBet);
                    settings.setNumDecks(decks);

                    fSettings.dispose();
                    fMain.setVisible(true);
                } 
                catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(fSettings, "Please enter valid whole numbers for all settings.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }
			}
		});

        // Add Back Button Functionality 
        btnBack.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                fSettings.dispose();
				fMain.setVisible(true);
			}
		});
    }
}