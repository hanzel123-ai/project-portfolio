import javax.swing.*;
import java.awt.*;

/**
 * Main frame for N-Queens solver with UI components.
 * Allows user to input N and choose solving algorithm.
 */
public class NQueenFrame extends JFrame {
    private JTextField nInput;
    private JComboBox<String> algoSelect;
    private NQueenPanel panel;
    private int[] initialState;

    public NQueenFrame() {
        setTitle("N-Queens - Hill Climbing & MRV Solver");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 750);
        setLayout(new BorderLayout());

        // Top panel with input and options
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter N:"));
        nInput = new JTextField("8", 5);
        topPanel.add(nInput);

        // Drop-down algorithm selector
        String[] options = {"Hill Climbing", "MRV"};
        algoSelect = new JComboBox<>(options);
        topPanel.add(algoSelect);

        JButton solveBtn = new JButton("Solve");
        solveBtn.addActionListener(e -> startSolving());
        topPanel.add(solveBtn);

        add(topPanel, BorderLayout.NORTH);

        // Initialize default state
        initialState = new int[8];
        for (int i = 0; i < 8; i++) initialState[i] = 0;
        panel = new NQueenPanel(initialState);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    /**
     * Start solving based on selected algorithm.
     */
    private void startSolving() {
        int n;
        try {
            n = Integer.parseInt(nInput.getText());
            if (n < 4) {
                JOptionPane.showMessageDialog(this, "Please enter N >= 4.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectedAlgo = (String) algoSelect.getSelectedItem();
        if (selectedAlgo.equals("Hill Climbing")) {
            NQueenSolver solver = new NQueenSolver(n);
            panel.setState(solver.getState());
            new Thread(() -> solver.solveWithHillClimbing(panel)).start();
        } else {
            NQueenMRVSolver mrvSolver = new NQueenMRVSolver(n);
            panel.setState(new int[n]); // Reset
            new Thread(() -> mrvSolver.solveWithMRV(0, panel)).start();
        }
    }
}
