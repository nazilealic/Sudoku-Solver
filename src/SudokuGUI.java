import javax.swing.*;
import javax.swing.text.AbstractDocument;
import java.awt.*;

public class SudokuGUI extends JFrame {

    private static final Color SOLVED_TEXT_COLOR = new Color(194, 137, 153); // Çözülen sayıların rengi (Mat Rose)
    private static final Color ERROR_CELL_BG = new Color(254, 202, 202); // Hatalı giriş hücre zemini (Soft Kırmızı)

    // Soft Pastel Rose / Sakura Paleti
    private static final Color BG_COLOR = new Color(250, 245, 245); // Çok Hafif Kirli Beyaz / Rose Tint
    private static final Color CARD_COLOR = new Color(242, 230, 233); // Yumuşak Pastel Gül Paneli
    private static final Color CELL_BG = new Color(255, 255, 255); // Hücre İçleri Net Beyaz
    private static final Color GRID_LINE_COLOR = new Color(194, 137, 153); // Mat Mürdüm/Rose 3x3 Kalın Çizgiler
    private static final Color INNER_LINE_COLOR = new Color(230, 210, 215);// İnce Soft Çizgiler
    private static final Color TEXT_COLOR = new Color(74, 55, 62); // Göz Yormayan Koyu Gül-Kahve Yazı
    private static final Color ACCENT_BTN = new Color(205, 145, 162); // Soft Dusty Rose Butonlar

    private JTextField[][] cells = new JTextField[SudokuConstants.SIZE][SudokuConstants.SIZE];

    private JLabel timerLabel;
    private int elapsedSeconds = 0;
    private Timer timer;

    private JComboBox<String> difficultyBox;

    public SudokuGUI() {
        getContentPane().setBackground(BG_COLOR);

        setTitle("Sudoku Solver");

        setSize(600, 680);

        setResizable(false); // sabit pencere olsub kullanıcı değiştirirse diğer kısımlar kayabilir

        setLocationRelativeTo(null); // pencere ekranın tam ortasında olsun.

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(BG_COLOR);
        panel.setFocusable(true); // Panelin klavye odağı alabilmesini sağlar.

        panel.setLayout(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Sudoku Solver", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(TEXT_COLOR);

        timerLabel = new JLabel("Time: 00:00", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
        timerLabel.setForeground(TEXT_COLOR);

        titleLabel.setBackground(CARD_COLOR);
        titleLabel.setOpaque(true);

        titleLabel.setBorder( // başlığın etrafına boşluk (padding) koyuyoruz
                BorderFactory.createEmptyBorder(12, 0, 5, 0));

        timerLabel.setBackground(CARD_COLOR);
        timerLabel.setOpaque(true);
        timerLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(CARD_COLOR);
        headerPanel.setBorder(BorderFactory.createLineBorder(INNER_LINE_COLOR, 1));

        headerPanel.add(titleLabel);
        headerPanel.add(timerLabel);

        panel.add(headerPanel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel();
        boardPanel.setBackground(BG_COLOR);
        boardPanel.setLayout(new GridLayout(SudokuConstants.SIZE, SudokuConstants.SIZE));

        for (int row = 0; row < SudokuConstants.SIZE; row++) {
            for (int col = 0; col < SudokuConstants.SIZE; col++) {
                cells[row][col] = new JTextField();// her koordinat için bir kutu oluşturduk.

                // cells[row][col] nesnesi oluşturulduktan hemen sonra:
cells[row][col].getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
    @Override
    public void insertUpdate(javax.swing.event.DocumentEvent e) {
        SwingUtilities.invokeLater(() -> highlightInvalidCells());
    }

    @Override
    public void removeUpdate(javax.swing.event.DocumentEvent e) {
        SwingUtilities.invokeLater(() -> highlightInvalidCells());
    }

    @Override
    public void changedUpdate(javax.swing.event.DocumentEvent e) {
        SwingUtilities.invokeLater(() -> highlightInvalidCells());
    }
});

                ((AbstractDocument) cells[row][col].getDocument())
                        .setDocumentFilter(new DigitFilter()); // Bu Sudoku hücresinin yazı belgesini al ve kullanıcı
                                                               // girişlerini DigitFilter sınıfıyla kontrol et

                cells[row][col].setPreferredSize(new java.awt.Dimension(50, 50));

                cells[row][col].setFont(
                        new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));

                cells[row][col].setHorizontalAlignment(SwingConstants.CENTER);

                cells[row][col].setBackground(CELL_BG);

                cells[row][col].setForeground(TEXT_COLOR);
                cells[row][col].setCaretColor(ACCENT_BTN);

                int top = row % SudokuConstants.BOX_SIZE == 0 ? 3 : 1;// row 3k ise 3 pixel değilse 1 pixel
                int left = col % SudokuConstants.BOX_SIZE == 0 ? 3 : 1;
                int bottom = row % SudokuConstants.BOX_SIZE == 2 ? 3 : 1;
                int right = col % SudokuConstants.BOX_SIZE == 2 ? 3 : 1;

                Color borderColor = (top == 3 || left == 3 || bottom == 3 || right == 3)
                        ? GRID_LINE_COLOR
                        : INNER_LINE_COLOR;

                cells[row][col].setBorder(
                        BorderFactory.createMatteBorder(
                                top,
                                left,
                                bottom,
                                right,
                                borderColor));

                boardPanel.add(cells[row][col]);
            }
        }

        panel.add(boardPanel, BorderLayout.CENTER);

        difficultyBox = new JComboBox<>(new String[] { "Easy", "Medium", "Hard" });
        difficultyBox.setSelectedItem("Medium");
        difficultyBox.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        difficultyBox.setBackground(CARD_COLOR);
        difficultyBox.setForeground(TEXT_COLOR);

        JPanel difficultyPanel = new JPanel();
        difficultyPanel.setBackground(BG_COLOR);

        JLabel difficultyLabel = new JLabel("Difficulty:");
        difficultyLabel.setFont(new java.awt.Font("Segoe UI", Font.BOLD, 14));
        difficultyLabel.setForeground(TEXT_COLOR);

        difficultyPanel.add(difficultyLabel);
        difficultyPanel.add(difficultyBox);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        buttonPanel.setBackground(BG_COLOR);

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 15, 20));

        JButton generateButton = createStyledButton("Generate");

        generateButton.addActionListener(e -> {
            int[][] board = new int[SudokuConstants.SIZE][SudokuConstants.SIZE];

            SudokuGenerator.generateBoard(board);
            String difficulty = (String) difficultyBox.getSelectedItem();

            int emptyCells;

            if (difficulty.equals("Easy")) {
                emptyCells = 20;
            } else if (difficulty.equals("Medium")) {
                emptyCells = 30;
            } else {
                emptyCells = 40;
            }
            SudokuGenerator.generatePuzzle(board, emptyCells);

            displayBoard(board);

            elapsedSeconds = 0;
            timerLabel.setText("Time: 00:00");
            timer.start();

        });

        buttonPanel.add(generateButton);

        JButton solveButton = createStyledButton("Solve");

        solveButton.addActionListener(e -> {
            int[][] initialBoard = readBoardFromGUI();

            if (!SudokuValidator.hasValidStructure(initialBoard)) {
                JOptionPane.showMessageDialog(this, "gecersiz sudoku yapisi");
                return;
            }

            if (!SudokuValidator.isBoardValid(initialBoard)) {
                JOptionPane.showMessageDialog(this, "Sudoku'da tekrar eden sayilar var!");
                return;
            }

            int[][] solvedBoard = readBoardFromGUI();

            if (!SudokuSolver.solveBoard(solvedBoard)) {
                JOptionPane.showMessageDialog(this, "Sudoku çözülemiyor");
                return;
            }

            // Çözülen tahtayı ekrana basarken ilk başta dolu olan ve sonradan çözülenleri ayırt et
            displaySolvedBoard(initialBoard, solvedBoard);
            timer.stop();
        });

        buttonPanel.add(solveButton);

        JButton clearButton = createStyledButton("Clear");

        clearButton.addActionListener(e -> {
            for (int row = 0; row < SudokuConstants.SIZE; row++) {
                for (int col = 0; col < SudokuConstants.SIZE; col++) {
                    cells[row][col].setText("");
                    cells[row][col].setForeground(TEXT_COLOR);
                }
            }
            timer.stop();
            elapsedSeconds = 0;
            timerLabel.setText("Time: 00:00");
        });

        buttonPanel.add(clearButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BG_COLOR);

        bottomPanel.add(difficultyPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        setVisible(true);
        panel.requestFocusInWindow(); // başlangıç odağını panele verir, ilk JTextField otomatik seçili gelmez.

        timer = new Timer(1000, e -> {
            elapsedSeconds++;

            int minutes = elapsedSeconds / 60;
            int seconds = elapsedSeconds % 60;

            timerLabel.setText(
                    String.format("Time: %02d:%02d", minutes, seconds));
        });
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBackground(ACCENT_BTN);
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // 1 tane sayı girişine izin veren kod:
    private static class DigitFilter extends javax.swing.text.DocumentFilter {

        @Override
        public void replace(
                FilterBypass fb,
                int offset,
                int length,
                String text,
                javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException {

            String currentText = fb.getDocument().getText(
                    0,
                    fb.getDocument().getLength());

            String newText = currentText.substring(0, offset)
                    + text
                    + currentText.substring(offset + length);

            if (newText.matches("[1-9]?")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }

        @Override
        public void insertString(
                FilterBypass fb,
                int offset,
                String text,
                javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException {

            replace(fb, offset, 0, text, attrs);
        }
    }

    private int[][] readBoardFromGUI() { // int e dönüşüm
        int[][] board = new int[SudokuConstants.SIZE][SudokuConstants.SIZE];

        for (int row = 0; row < SudokuConstants.SIZE; row++) {
            for (int col = 0; col < SudokuConstants.SIZE; col++) {

                String text = cells[row][col].getText();

                if (text.equals("")) {
                    board[row][col] = SudokuConstants.EMPTY;
                } else {
                    board[row][col] = Integer.parseInt(text);
                }
            }
        }
        return board;
    }

    private void displayBoard(int[][] board) {// string e ddönüşüm
        for (int row = 0; row < SudokuConstants.SIZE; row++) {
            for (int col = 0; col < SudokuConstants.SIZE; col++) {
                cells[row][col].setForeground(TEXT_COLOR);
                if (board[row][col] == SudokuConstants.EMPTY) {
                    cells[row][col].setText("");
                } else {
                    cells[row][col].setText(String.valueOf(board[row][col]));
                }
            }
        }
    }

    private void displaySolvedBoard(int[][] initialBoard, int[][] solvedBoard) {
        for (int row = 0; row < SudokuConstants.SIZE; row++) {
            for (int col = 0; col < SudokuConstants.SIZE; col++) {
                cells[row][col].setText(String.valueOf(solvedBoard[row][col]));
                
                // Eğer hücre başlangıçta boşsa (yani solver bulduysa) rengini SOLVED_TEXT_COLOR yap
                if (initialBoard[row][col] == SudokuConstants.EMPTY) {
                    cells[row][col].setForeground(SOLVED_TEXT_COLOR);
                } else {
                    cells[row][col].setForeground(TEXT_COLOR);
                }
            }
        }
    }

    private void highlightInvalidCells() {
    int[][] currentBoard = readBoardFromGUI();

    for (int row = 0; row < SudokuConstants.SIZE; row++) {
        for (int col = 0; col < SudokuConstants.SIZE; col++) {
            int val = currentBoard[row][col];
            
            if (val != SudokuConstants.EMPTY) {
                // Geçici olarak değeri silip sistemde çakışma var mı bakıyoruz
                currentBoard[row][col] = SudokuConstants.EMPTY;
                
                if (!SudokuValidator.isValidMove(currentBoard, row, col, val)) {
                    cells[row][col].setBackground(ERROR_CELL_BG);
                } else {
                    cells[row][col].setBackground(CELL_BG);
                }
                
                currentBoard[row][col] = val; // Değeri geri koyuyoruz
            } else {
                cells[row][col].setBackground(CELL_BG);
            }
        }
    }
}
}