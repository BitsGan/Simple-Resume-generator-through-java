import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ResumeBuilder extends JFrame implements ActionListener {
    JTabbedPane tabs;
    JPanel inputPanel, outputPanel;
    JTextField nameField, emailField, phoneField, educationField;
    JTextArea skillsArea, experienceArea;
    JTextArea resumeArea;
    JButton generateButton;

    public ResumeBuilder() {
        setTitle("Resume Builder");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabs = new JTabbedPane();

        // Input Panel
        inputPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        educationField = new JTextField();
        skillsArea = new JTextArea(3, 20);
        experienceArea = new JTextArea(3, 20);

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(phoneField);
        inputPanel.add(new JLabel("Education:"));
        inputPanel.add(educationField);
        inputPanel.add(new JLabel("Skills:"));
        inputPanel.add(new JScrollPane(skillsArea));
        inputPanel.add(new JLabel("Experience:"));
        inputPanel.add(new JScrollPane(experienceArea));

        generateButton = new JButton("Generate Resume");
        generateButton.addActionListener(this);
        inputPanel.add(generateButton);

        // Output Panel
        outputPanel = new JPanel(new BorderLayout());
        resumeArea = new JTextArea();
        resumeArea.setEditable(false);
        outputPanel.add(new JScrollPane(resumeArea), BorderLayout.CENTER);

        tabs.add("Input", inputPanel);
        tabs.add("Resume", outputPanel);

        add(tabs);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String education = educationField.getText();
        String skills = skillsArea.getText();
        String experience = experienceArea.getText();

        StringBuilder resume = new StringBuilder();
        resume.append("Resume:\n");
        resume.append("----------------------------\n");
        resume.append("Name: ").append(name).append("\n");
        resume.append("Email: ").append(email).append("\n");
        resume.append("Phone: ").append(phone).append("\n\n");
        resume.append("Education:\n").append(education).append("\n\n");
        resume.append("Skills:\n").append(skills).append("\n\n");
        resume.append("Experience:\n").append(experience);

        resumeArea.setText(resume.toString());
        tabs.setSelectedIndex(1);
    }

    public static void main(String[] args) {
        new ResumeBuilder();
    }
}
