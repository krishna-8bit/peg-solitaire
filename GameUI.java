import javax.swing.*;
import java.awt.*;

public class GameUI extends JFrame {

    private Board board;
    private GameLogic logic;
    private PegButton[][] buttons;

    private final int SIZE = 7;

    private int selectedRow = -1;
    private int selectedCol = -1;

    public GameUI() {

        board = new Board();
        logic = new GameLogic(board);
        buttons = new PegButton[SIZE][SIZE];

        setTitle("Peg Solitaire");
        setSize(650, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30, 30, 50));

        createTopPanel();
        createBoardPanel();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void createTopPanel() {

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(30, 30, 50));

        JButton newGameBtn = new JButton("New Game");
        newGameBtn.setFocusPainted(false);
        newGameBtn.setBackground(new Color(255, 140, 0));
        newGameBtn.setForeground(Color.WHITE);

        newGameBtn.addActionListener(e -> startNewGame());

        topPanel.add(newGameBtn);
        add(topPanel, BorderLayout.NORTH);
    }

    private void createBoardPanel() {

        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(SIZE, SIZE));
        boardPanel.setBackground(new Color(40, 40, 60));

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {

                PegButton button = new PegButton(board.getCell(i, j));
                buttons[i][j] = button;

                final int r = i;
                final int c = j;

                button.addActionListener(e -> handleClick(r, c));

                boardPanel.add(button);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
    }

    private void handleClick(int row, int col) {

        if (board.getCell(row, col) == Board.INVALID) return;

        if (selectedRow == -1) {

            if (board.getCell(row, col) == Board.PEG) {
                selectedRow = row;
                selectedCol = col;
                buttons[row][col].setSelectedPeg(true);
            }

        } else {

            boolean moved = logic.makeMove(selectedRow, selectedCol, row, col);

            clearSelections();
            selectedRow = -1;
            selectedCol = -1;

            if (moved) {
                refreshBoard();
                checkGameState();
            }
        }
    }

    private void clearSelections() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                buttons[i][j].setSelectedPeg(false);
    }

    private void refreshBoard() {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {

                int value = board.getCell(i, j);
                buttons[i][j].setValue(value);
                buttons[i][j].setEnabled(value != Board.INVALID);
            }
        }
    }

    private void checkGameState() {

        if (board.countPegs() == 1) {
            JOptionPane.showMessageDialog(this, "🎉 You Won!");
            return;
        }

        if (!hasMovesLeft()) {
            JOptionPane.showMessageDialog(this, "Game Over! No Moves Left.");
        }
    }

    private boolean hasMovesLeft() {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {

                if (board.getCell(i, j) == Board.PEG) {

                    if (logic.isValidMove(i, j, i, j + 2)) return true;
                    if (logic.isValidMove(i, j, i, j - 2)) return true;
                    if (logic.isValidMove(i, j, i + 2, j)) return true;
                    if (logic.isValidMove(i, j, i - 2, j)) return true;
                }
            }
        }

        return false;
    }

    private void startNewGame() {

        board = new Board();
        logic = new GameLogic(board);

        selectedRow = -1;
        selectedCol = -1;

        refreshBoard();
    }
}