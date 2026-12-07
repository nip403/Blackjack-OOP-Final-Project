import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class GameGUI {
    //Private Instance Variables
    private JFrame fGame;
    private JFrame fMain;
    private GameEngine game;
    private JLabel lblBalance;
    private JLabel lblRounds;
    private JLabel lblCurrentBet;
    private JLabel lblDealerTitle;
    private JLabel lblDealerCards;
    private JLabel lblPlayerTitle;
    private JLabel lblPlayerCards;
    private JLabel lblMessage;
    private JLabel lblBetPrompt;
    private JTextField txtBet;
    private JButton btnPlaceBet;
    private JButton btnHit;
    private JButton btnStand;
    private JButton btnMenu;

    // GameGUI Constructor
    public GameGUI(JFrame fMain, GameEngine game){
        this.fMain = fMain;
        this.game = game;
        initFrame();
        initComponents();
        initListeners();
        updateUI();
        fGame.setVisible(true);
    }

    // Instantiate Frame and Adjust Display Size
    private void initFrame(){
        fGame = new JFrame();
	    fGame.setSize(900, 650);
        fGame.setLayout(null);
        fGame.setTitle("Blackjack - Game");
        fGame.setLocationRelativeTo(null);
        fGame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fGame.setResizable(false);
    }

    // Instantiate Components
    private void initComponents(){
        // Instantiate Labels for Top Status Bar
        lblBalance = new JLabel("Balance: $0");
        lblRounds = new JLabel("Rounds Left: 0");
        lblCurrentBet = new JLabel("Current Bet: $0");
        fGame.add(lblBalance);
        fGame.add(lblRounds);
        fGame.add(lblCurrentBet);

        // Instantiate Labels for Dealer & Player Area
        lblDealerTitle = new JLabel("Dealer's Hand:");
        lblDealerCards = new JLabel("");
        lblPlayerTitle = new JLabel("Player's Hand: ");
        lblPlayerCards = new JLabel("");
        fGame.add(lblDealerTitle);
        fGame.add(lblDealerCards);
        fGame.add(lblPlayerTitle);
        fGame.add(lblPlayerCards);

        // Instantiate Center Message & Bet Prompt Labels
        lblMessage = new JLabel("Place your bet to begin!");
        lblBetPrompt = new JLabel("Bet: ");
        fGame.add(lblMessage);
        fGame.add(lblBetPrompt);

        // Instantiate Interactive Controls 
        txtBet = new JTextField();
        btnPlaceBet = new JButton("Place Bet");
        btnHit = new JButton("Hit");
        btnStand = new JButton("Stand");
        btnMenu = new JButton("Main Menu");
        fGame.add(txtBet);
        fGame.add(btnPlaceBet);
        fGame.add(btnHit);
        fGame.add(btnStand);
        fGame.add(btnMenu);


        //Set Bounds 
        lblBalance.setBounds(40, 25, 240, 35);
        lblRounds.setBounds(330, 25, 240, 35);
        lblCurrentBet.setBounds(620, 25, 240, 35);
        lblDealerTitle.setBounds(200, 90, 500, 35);
        lblDealerCards.setBounds(150, 135, 600, 50);
        lblMessage.setBounds(100, 220, 700, 45);
        lblPlayerTitle.setBounds(200, 295, 500, 35);
        lblPlayerCards.setBounds(150, 340, 600, 50);
        lblBetPrompt.setBounds(150, 430, 260, 35);
        txtBet.setBounds(425, 430, 120, 35);
        btnPlaceBet.setBounds(565, 430, 150, 35);
        btnHit.setBounds(260, 495, 170, 45);
        btnStand.setBounds(470, 495, 170, 45);
        btnMenu.setBounds(365, 555, 170, 35);

        //Set Alignment 
        lblRounds.setHorizontalAlignment(SwingConstants.CENTER);
        lblDealerTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblDealerCards.setHorizontalAlignment(SwingConstants.CENTER);
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        lblPlayerTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblPlayerCards.setHorizontalAlignment(SwingConstants.CENTER);
        lblBetPrompt.setHorizontalAlignment(SwingConstants.RIGHT);
        txtBet.setHorizontalAlignment(SwingConstants.CENTER);
        lblCurrentBet.setHorizontalAlignment(SwingConstants.RIGHT);
        lblBalance.setHorizontalAlignment(SwingConstants.LEFT);

        //Adjust Fonts
        lblBalance.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblRounds.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblCurrentBet.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblDealerTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblPlayerTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblDealerCards.setFont(new Font("SansSerif", Font.PLAIN, 26));
        lblPlayerCards.setFont(new Font("SansSerif", Font.PLAIN, 26));
        lblMessage.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblBetPrompt.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtBet.setFont(new Font("SansSerif", Font.PLAIN, 16));
        btnPlaceBet.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnHit.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnStand.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnMenu.setFont(new Font("SansSerif", Font.BOLD, 16));
    }

    //Initialize Action Listeners
    private void initListeners(){
        // Add Place Bet Button Functionality 
        btnPlaceBet.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                try {
                    int amount = Integer.parseInt(txtBet.getText().trim());
                    boolean valid = game.placeBet(amount);

                    if(!valid){
                        JOptionPane.showMessageDialog(fGame, "Invalid bet. Please enter a valid amount.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    else{
                        txtBet.setText("");
                        updateUI();
                    }
                } 
                catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(fGame, "Please enter valid bet.", 
                                                             "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }

                System.out.println("Place Bet Pressed");
			}
		});

        // Add Hit Button Functionality 
        btnHit.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                game.hit();
                updateUI();
			}
		});

        // Add Stand Button Functionality 
        btnStand.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                game.stand();
                updateUI();
			}
		});

        // Add Menu Button Functionality 
        btnMenu.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
                fGame.dispose();
                fMain.setVisible(true);
			}
		});
    }

    private void updateUI(){
        // Update the Top Labels
        lblBalance.setText("Balance: $" + game.getBalance());
        lblRounds.setText("Rounds Left: " + game.getRoundsLeft());
        lblCurrentBet.setText("Current Bet: $" + game.getBet());
        lblBetPrompt.setText("Bet ($" + game.getMinBet() + " - $" + game.getMaxBet() + "):");

        // Update the Cards
        lblPlayerCards.setText(game.getPlayerHand().toString());
        lblPlayerTitle.setText("Player's Hand (Value: " + game.getPlayerHand().getValue() + ")");
        
        if(game.isPlayerTurn()){
            lblDealerCards.setText(game.getDealerHand().getCard(0) + "  [Hidden]");
            lblDealerTitle.setText("Dealer's Hand (Value: ?)");
            
            // Conditionally Locking/Unlocking Buttons
            btnHit.setEnabled(true);
            btnStand.setEnabled(true);
            txtBet.setEnabled(false);
            btnPlaceBet.setEnabled(false);
        }
        else{
            lblDealerCards.setText(game.getDealerHand().toString());
            lblDealerTitle.setText("Dealer's Hand (Value: " + game.getDealerHand().getValue() + ")");
            
            // Conditionally Locking/Unlocking Buttons
            btnHit.setEnabled(false);
            btnStand.setEnabled(false);
            txtBet.setEnabled(!game.isGameOver());
            btnPlaceBet.setEnabled(!game.isGameOver());
        }

        // Update Center Status Message
        if(game.isGameOver()){
            lblMessage.setText(game.getMessage() + " Game Over! Final Balance: $" + game.getBalance());
        }
        else if(game.isPlayerTurn()){
            lblMessage.setText("Your turn: Hit or Stand?");
        }
        else if(game.getMessage().isEmpty()){
            lblMessage.setText("Place your bet to start the round!");
        }
        else{
            lblMessage.setText(game.getMessage());
        }
    }
}
