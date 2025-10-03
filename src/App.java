import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

// Entry point of the application
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}

// MAIN MENU FRAME: Displays three buttons for SPBOX, CPBOX, and EPBOX
class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("PERMUTATIONS PBOX");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 3, 0, 0));

        // Button for SPBOX
        JButton spBoxBtn = new JButton("SPBOX");
        spBoxBtn.setBackground(new Color(172,229,238));
        // Button for CPBOX
        JButton cpBoxBtn = new JButton("CPBOX");
        cpBoxBtn.setBackground(new Color(137,207,240));
        // Button for EPBOX
        JButton epBoxBtn = new JButton("EPBOX");
        epBoxBtn.setBackground(new Color(161,202,241));

        // Open respective frames when buttons are clicked
        spBoxBtn.addActionListener(e -> new SPBoxFrame().setVisible(true));
        cpBoxBtn.addActionListener(e -> new CPBoxFrame().setVisible(true));
        epBoxBtn.addActionListener(e -> new EPBoxFrame().setVisible(true));

        add(spBoxBtn);
        add(cpBoxBtn);
        add(epBoxBtn);
    }
}

// BASE FRAME: Abstract class for SPBOX, CPBOX, and EPBOX frames
abstract class PBoxFrame extends JFrame {
    protected JTextField inputField; // Field for user input
    protected JTextArea resultArea;  // Area to display result
    protected JComboBox<String> inputTypeBox; // Dropdown for input type

    public PBoxFrame(String title) {
        setTitle(title);
        setSize(500, 200);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top panel for input and controls
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Enter Data:"));
        inputField = new JTextField(15);
        topPanel.add(inputField);

        // Dropdown for selecting input type (Letter, Numeric, or Both)
        inputTypeBox = new JComboBox<>(new String[]{"Letter", "Numeric", "Both"});
        topPanel.add(new JLabel("Input Type:"));
        topPanel.add(inputTypeBox);

        // Generate button
        JButton runBtn = new JButton("Generate");
        runBtn.setBackground(new Color(110,127,128));
        runBtn.addActionListener(e -> process());
        topPanel.add(runBtn);

        // Make "Generate" button respond to Enter key
        getRootPane().setDefaultButton(runBtn);

        add(topPanel, BorderLayout.NORTH);

        // Center panel for result display
        JPanel centerPanel = new JPanel(new GridLayout(1, 1, 5, 5));

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createTitledBorder("Result"));

        centerPanel.add(new JScrollPane(resultArea));

        add(centerPanel, BorderLayout.CENTER);
    }

    // Validates user input based on type and length
    protected boolean isValidInput(String data, int requiredLength) {
        String inputType = (String) inputTypeBox.getSelectedItem();
        if (data.length() != requiredLength) {
            JOptionPane.showMessageDialog(this, "Please enter " + requiredLength + " characters.");
            return false;
        }
        if ("Letter".equals(inputType)) {
            // Only letters allowed for Letter input
            if (!data.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(this, "Only letters are allowed for Letter input.");
                return false;
            }
        } else if ("Numeric".equals(inputType)) {
            // Allow digits and symbols for numeric input
            if (!data.matches("[\\d!@#$%^&*()_+\\-=\\[\\]{};':\",.<>/?`~|\\\\]+")) {
                JOptionPane.showMessageDialog(this, "Only numbers and symbols are allowed for Numeric input.");
                return false;
            }
        } else if ("Both".equals(inputType)) {
            // Allow letters, digits, and symbols for Both input
            if (!data.matches("[a-zA-Z\\d!@#$%^&*()_+\\-=\\[\\]{};':\",.<>/?`~|\\\\]+")) {
                JOptionPane.showMessageDialog(this, "Only letters, numbers, and symbols are allowed for Both input.");
                return false;
            }
        }
        return true;
    }

    // Abstract method to be implemented by subclasses for processing input
    protected abstract void process();
}

// SPBOX FRAME: Handles SPBOX logic
class SPBoxFrame extends PBoxFrame {
    public SPBoxFrame() {
        super("SPBOX");
    }

    @Override
    protected void process() {
        String data = inputField.getText().trim();
        if (!isValidInput(data, 5)) return;

        // Shuffle the input characters
        List<Character> chars = new ArrayList<>();
        for (char c : data.toCharArray()) chars.add(c);
        Collections.shuffle(chars);

        // Replace a random character with 'I'
        int replaceIndex = new Random().nextInt(chars.size());
        chars.set(replaceIndex, 'I');

        // Build and display the result
        StringBuilder result = new StringBuilder();
        for (char c : chars) result.append(c);

        resultArea.setText(result.toString());
    }
}

// CPBOX FRAME: Handles CPBOX logic
class CPBoxFrame extends PBoxFrame {
    public CPBoxFrame() {
        super("CPBOX");
    }

    @Override
    protected void process() {
        String data = inputField.getText().trim();
        if (!isValidInput(data, 5)) return;

        // Shuffle the input characters
        List<Character> chars = new ArrayList<>();
        for (char c : data.toCharArray()) chars.add(c);
        Collections.shuffle(chars);

        // Pick first 3 characters after shuffle
        List<Character> picked = new ArrayList<>(chars.subList(0, 3));

        // Replace a random character with 'D'
        int replaceIndex = new Random().nextInt(3);
        picked.set(replaceIndex, 'D');

        // Build and display the result
        StringBuilder result = new StringBuilder();
        for (char c : picked) result.append(c);

        resultArea.setText(result.toString());
    }
}

// EPBOX FRAME: Handles EPBOX logic
class EPBoxFrame extends PBoxFrame {
    public EPBoxFrame() {
        super("EPBOX");
    }

    @Override
    protected void process() {
        String data = inputField.getText().trim();
        if (!isValidInput(data, 3)) return;

        // Shuffle the input characters
        List<Character> chars = new ArrayList<>();
        for (char c : data.toCharArray()) chars.add(c);
        Collections.shuffle(chars);

        // Add 'I' and 'D', then shuffle again
        List<Character> expanded = new ArrayList<>(chars);
        expanded.add('I');
        expanded.add('D');
        Collections.shuffle(expanded);

        // Build and display the result
        StringBuilder result = new StringBuilder();
        for (char c : expanded) result.append(c);

        resultArea.setText(result.toString());
    }
}
