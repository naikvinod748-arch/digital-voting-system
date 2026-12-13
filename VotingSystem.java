
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;

public class VotingSystem extends JFrame implements ActionListener {

    JTextField voterName, voterID;

    JRadioButton candidate1, candidate2, candidate3;
    ButtonGroup candidates;

    JButton voteButton, resultButton, resetButton;

    int votes1 = 0;
    int votes2 = 0;
    int votes3 = 0;

    HashSet<String> votedIDs = new HashSet<>();

    public VotingSystem() {

        setTitle("Digital Voting System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 255));

        JLabel title = new JLabel("DIGITAL VOTING SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(90, 20, 350, 35);
        panel.add(title);

        // Voter Name
        JLabel nameLabel = new JLabel("Voter Name:");
        nameLabel.setBounds(50, 90, 120, 30);
        panel.add(nameLabel);

        voterName = new JTextField();
        voterName.setBounds(180, 90, 230, 30);
        panel.add(voterName);

        // Voter ID
        JLabel idLabel = new JLabel("Voter ID:");
        idLabel.setBounds(50, 140, 120, 30);
        panel.add(idLabel);

        voterID = new JTextField();
        voterID.setBounds(180, 140, 230, 30);
        panel.add(voterID);

        // Candidate Selection
        JLabel candidateLabel = new JLabel("Select Candidate:");
        candidateLabel.setBounds(50, 200, 150, 30);
        panel.add(candidateLabel);

        candidate1 = new JRadioButton("Candidate A");
        candidate1.setBounds(180, 200, 150, 30);

        candidate2 = new JRadioButton("Candidate B");
        candidate2.setBounds(180, 240, 150, 30);

        candidate3 = new JRadioButton("Candidate C");
        candidate3.setBounds(180, 280, 150, 30);

        candidate1.setBackground(new Color(230, 240, 255));
        candidate2.setBackground(new Color(230, 240, 255));
        candidate3.setBackground(new Color(230, 240, 255));

        candidates = new ButtonGroup();
        candidates.add(candidate1);
        candidates.add(candidate2);
        candidates.add(candidate3);

        panel.add(candidate1);
        panel.add(candidate2);
        panel.add(candidate3);

        // Buttons
        voteButton = new JButton("Cast Vote");
        voteButton.setBounds(40, 350, 120, 35);
        panel.add(voteButton);

        resultButton = new JButton("View Results");
        resultButton.setBounds(175, 350, 130, 35);
        panel.add(resultButton);

        resetButton = new JButton("Reset");
        resetButton.setBounds(320, 350, 100, 35);
        panel.add(resetButton);

        voteButton.addActionListener(this);
        resultButton.addActionListener(this);
        resetButton.addActionListener(this);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == voteButton) {

            String name = voterName.getText().trim();
            String id = voterID.getText().trim();

            if (name.isEmpty() || id.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter voter name and ID!");
                return;
            }

            if (votedIDs.contains(id)) {
                JOptionPane.showMessageDialog(this,
                    "This voter has already voted!");
                return;
            }

            if (candidate1.isSelected()) {
                votes1++;
            }
            else if (candidate2.isSelected()) {
                votes2++;
            }
            else if (candidate3.isSelected()) {
                votes3++;
            }
            else {
                JOptionPane.showMessageDialog(this,
                    "Please select a candidate!");
                return;
            }

            votedIDs.add(id);

            JOptionPane.showMessageDialog(this,
                "Your vote has been recorded successfully!");

            voterName.setText("");
            voterID.setText("");
            candidates.clearSelection();
        }

        else if (e.getSource() == resultButton) {

            String winner;

            if (votes1 > votes2 && votes1 > votes3) {
                winner = "Candidate A";
            }
            else if (votes2 > votes1 && votes2 > votes3) {
                winner = "Candidate B";
            }
            else if (votes3 > votes1 && votes3 > votes2) {
                winner = "Candidate C";
            }
            else {
                winner = "Tie";
            }

            String result =
                "VOTING RESULTS\n\n" +
                "Candidate A: " + votes1 + " votes\n" +
                "Candidate B: " + votes2 + " votes\n" +
                "Candidate C: " + votes3 + " votes\n\n" +
                "Total Votes: " +
                (votes1 + votes2 + votes3) +
                "\nWinner: " + winner;

            JOptionPane.showMessageDialog(this, result,
                "Election Results",
                JOptionPane.INFORMATION_MESSAGE);
        }

        else if (e.getSource() == resetButton) {

            voterName.setText("");
            voterID.setText("");
            candidates.clearSelection();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new VotingSystem());
    }
}
