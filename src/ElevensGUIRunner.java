
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.*;

public class ElevensGUIRunner extends JFrame {

    private ArrayList<Cards> board;           // The game board (ElevensBoard)
    private JButton[] cardButtons; // One button per card on the table
    private boolean[] selected;    // true = this card is clicked/selected
    private JPanel cardPanel;      // The grid that holds the 9 card buttons

    /**
     * Constructor - sets up the entire GUI window Students: You do NOT need to
     * change anything in the constructor.
     */
    public ElevensGUIRunner(ArrayList<Cards> board) {
        this.board = board;
        
        this.cardButtons = new JButton[board.size()];
        this.selected = new boolean[board.size()];

        setTitle("Elevens Game");
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create the 3x3 grid for the cards
        cardPanel = new JPanel();
        cardPanel.setLayout(new GridLayout(3, 3, 10, 10));

        // Create 9 clickable card buttons
        for (int i = 0; i < board.size(); i++) {
            cardButtons[i] = createCardButton(i);
            cardPanel.add(cardButtons[i]);
        }

        add(cardPanel, BorderLayout.CENTER);

        // Bottom panel with "Replace Selected" and "Restart Game" buttons
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        JButton replaceBtn = new JButton("Replace Selected");
        replaceBtn.addActionListener(e -> replaceCards());
        controlPanel.add(replaceBtn);

        JButton restartBtn = new JButton("Restart Game");
        restartBtn.addActionListener(e -> restartGame());
        controlPanel.add(restartBtn);

        add(controlPanel, BorderLayout.SOUTH);

        updateDisplay();   // Show the first 9 cards
        setVisible(true);
    }

    // =====================================================================
    // HELPER METHOD - creates one clickable card button
    // Students: You do NOT need to change this method.
    // =====================================================================
    private JButton createCardButton(final int index) {
        JButton btn = new JButton();
        btn.setPreferredSize(new Dimension(100, 140));
        btn.addActionListener(e -> toggleSelection(index));
        return btn;
    }

    // =====================================================================
    // STUDENT LOGIC 1: toggleSelection
    // =====================================================================
    private void toggleSelection(int index) {
        // TODO: Student task
        // Think:
        // 1. When a student clicks a card, we should flip its selection state.
        // 2. selected[index] is currently false → make it true (or true → false)
        // 3. After changing it, refresh the screen so the red border appears/disappears.
        //
        // Hint: one line to flip + one line to call updateDisplay()
        selected[index] = !selected[index];
        updateDisplay();

    }

    private void updateDisplay() {
        ArrayList<Cards> cards = board;
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i) != null) {
                try {
                    ImageIcon icon = new ImageIcon(ImageIO.read(
                            new File("src/images/" + cards.get(i).getImageFile()))
                            .getScaledInstance(100, 140, Image.SCALE_SMOOTH));
                    cardButtons[i].setIcon(icon);
                    cardButtons[i].setText("");
                } catch (Exception e) {
                    System.out.println("Error loading image: " + cards.get(i).getImageFile());
                    cardButtons[i].setText(cards.get(i).toString());
                    cardButtons[i].setIcon(null);
                }
            } else {
                cardButtons[i].setIcon(null);
                cardButtons[i].setText("Empty");
            }

            // Show red border if selected
            if (selected[i]) {
                cardButtons[i].setBorder(BorderFactory.createLineBorder(Color.RED, 5));
            } else {
                cardButtons[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            }
        }
    }

    // =====================================================================
    // STUDENT LOGIC 2: replaceCards (main game logic)
    // =====================================================================
    private void replaceCards() {
        // TODO: Student task - this is the most important method!
        // Think step by step:
        // Step 1: Count how many cards are currently selected
        //         (loop through selected[] array and count trues)
        //
        // Step 2: If zero cards selected → show message "Please select cards to replace!" and return
        //
        // Step 3: Create an int[] selectedIndexes that contains only the positions of selected cards
        //         (example: if slots 2 and 5 are selected → {2,5})
        //
        // Step 4: Ask the board if this is a legal move:

        ArrayList<Cards> chosen = new ArrayList<Cards>(); //empties everything
        ArrayList<Integer> selectedIndexes = new ArrayList<Integer>();
        for (int i = 0; i < selected.length; i++) {
            if (selected[i]) {
                chosen.add(board.get(i)); //get the chosen card objects
                selectedIndexes.add(i);
            }
        }
        if (chosen.size()==0) { //no cards
            JOptionPane.showMessageDialog(this, "Please select cards to replace!");
            return;
        }
        if (Cards.match(chosen)) {
            //pick new cards from stack
            for (int i = 0; i < selectedIndexes.size(); i++) {
                board.set(selectedIndexes.get(i), Logic.deck.get(Logic.prog));
                Logic.prog++;
                if (Logic.prog > Logic.deck.size()){
                    restartGame();
                    JOptionPane.showMessageDialog(this, "You win. Game Over!");
                }
                toggleSelection(selectedIndexes.get(i));
            }
        }
        else {
            JOptionPane.showMessageDialog(this, "Invalid move!");
        }

    }

    // =====================================================================
    // STUDENT LOGIC 3: restartGame
    // =====================================================================
    private void restartGame() {
        // TODO: Student task (only these 2 lines)
        // 1. Create a completely new board (this shuffles and deals new cards)
        //    board = new ElevensBoard();
        //
        // 2. Clear all selections

        // =================================================================
        // GUI CODE BELOW IS ALREADY WRITTEN FOR YOU (do NOT change or comment out)
        // =================================================================
        // Rebuild the 9 card buttons with the new board

        Logic.initialize();
        board = Logic.board;
        selected = new boolean[board.size()];

        cardPanel.removeAll();
        for (int i = 0; i < board.size(); i++) {
            cardButtons[i] = createCardButton(i);
            cardPanel.add(cardButtons[i]);
        }
        cardPanel.revalidate();
        cardPanel.repaint();

        updateDisplay();
        JOptionPane.showMessageDialog(this, "New Game Started!");
    }

    // =====================================================================
    // MAIN METHOD - starts the game
    // Students: You do NOT need to change main.
    // =====================================================================
    // public static void main(String[] args) {
    //     Board board = new Board();   // Creates a new Elevens game
    //     new ElevensGUIRunner(board);        // Opens the GUI window
    // }
}
