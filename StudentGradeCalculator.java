import javax.swing.*;
import java.awt.*;

public class StudentGradeCalculator extends JFrame {

    private JTextField subjectCountField;
    private JButton nextButton;
    private JPanel inputPanel;
    private JButton calculateButton;
    private JTextArea resultArea;
    private JTextField[] markFields;

    public StudentGradeCalculator() {
        setTitle("🎓 Student Grade Calculator");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Header
        JLabel titleLabel = new JLabel("STUDENT GRADE CALCULATOR", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLUE);
        add(titleLabel, BorderLayout.NORTH);

        // Subject count input
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter number of subjects: "));
        subjectCountField = new JTextField(5);
        topPanel.add(subjectCountField);
        nextButton = new JButton("Next ➜");
        topPanel.add(nextButton);
        add(topPanel, BorderLayout.CENTER);

        // Input panel (marks fields will be added dynamically)
        inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(0, 2, 10, 10));
        add(inputPanel, BorderLayout.SOUTH);

        // Result area
        resultArea = new JTextArea(8, 40);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(resultArea), BorderLayout.EAST);

        // Action for Next button
        nextButton.addActionListener(e -> createMarksFields());

        setVisible(true);
    }

    private void createMarksFields() {
        try {
            int numSubjects = Integer.parseInt(subjectCountField.getText().trim());
            if (numSubjects <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number of subjects!");
                return;
            }

            inputPanel.removeAll(); // Clear previous fields
            markFields = new JTextField[numSubjects];

            for (int i = 0; i < numSubjects; i++) {
                inputPanel.add(new JLabel("Marks for Subject " + (i + 1) + ": "));
                markFields[i] = new JTextField();
                inputPanel.add(markFields[i]);
            }

            calculateButton = new JButton("Calculate Result");
            inputPanel.add(calculateButton);

            calculateButton.addActionListener(e -> calculateResult(numSubjects));

            inputPanel.revalidate();
            inputPanel.repaint();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }

    private void calculateResult(int numSubjects) {
        int totalMarks = 0;
        for (int i = 0; i < numSubjects; i++) {
            try {
                int marks = Integer.parseInt(markFields[i].getText().trim());
                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(this, "Marks should be between 0 and 100!");
                    return;
                }
                totalMarks += marks;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid marks for subject " + (i + 1));
                return;
            }
        }

        double average = (double) totalMarks / numSubjects;
        String grade = getGrade(average);

        resultArea.setText("----- STUDENT RESULT -----\n");
        resultArea.append("Total Marks: " + totalMarks + " / " + (numSubjects * 100) + "\n");
        resultArea.append(String.format("Average Percentage: %.2f%%\n", average));
        resultArea.append("Grade: " + grade + "\n");
    }

    private String getGrade(double avg) {
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F (Fail)";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentGradeCalculator::new);
    }
}
