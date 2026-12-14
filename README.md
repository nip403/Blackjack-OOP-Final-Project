# Blackjack-OOP-Final-Project

A singleplayer Blackjack game written in Java using a Swing GUI. You play against the dealer for a set number of rounds, trying to finish with as much money as possible.

Note: JDK 18 is required to properly render the card suit symbols (♠ ♥ ♦ ♣).

## How to play

1. From the main menu, change **Settings** to adjust rules from default, then choose **New Game**.
2. Enter a bet within the allowed range and press **Place Bet**. You and the dealer each get two cards. One of the dealer's cards stays hidden.
3. Press **Hit** to draw a card or **Stand** to keep your hand. If you go over 21 you bust and lose the bet.
4. When you stand, the dealer reveals their hand and draws until reaching at least 17. The higher hand wins.
5. The game ends when you run out of rounds or your balance drops below the minimum bet.

**Main Menu** returns to the menu at any point, and **Continue** lets you resume the game.

### Rules

- Number cards are worth their face value, face cards are worth 10, and an Ace is worth 11 unless that would bust the hand, in which case it is worth 1.
- A winning hand pays 1:1. A natural Blackjack (21 on the first two cards) pays 3:2.
- If the dealer is dealt Blackjack, the round ends immediately.
- A tie is a push: your bet is returned.
- The dealer stands on >=17.
- The deck is reshuffled when it runs out of cards.

## Settings

| Setting  | Default | Notes                      |
|----------|---------|----------------------------|
| Rounds   | 10      | Must be positive           |
| Min Bet  | $10     | Must be positive           |
| Max Bet  | $500    | Must be at least Min Bet   |
| Decks    | 1       | 1 to 8                     |

Every game starts with a $1000 balance. Changed settings apply the next time you start a new game. You can never bet more than your current balance.