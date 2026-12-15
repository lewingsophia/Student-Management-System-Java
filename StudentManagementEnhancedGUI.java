import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

interface SearchableEnhanced {
	boolean matches(String keyword);
}

class SearchableStudentEnhanced implements SearchableEnhanced {
	protected String name, grade;
	protected double s1, s2, s3, average;

	public SearchableStudentEnhanced(String name, double s1, double s2, double s3) {
		this.name = name;
		this.s1 = s1;
		this.s2 = s2;
		this.s3 = s3;
		this.average = (s1 + s2 + s3) / 3.0;
	}

	public double getAverage() {
		return average;
	}

	@Override
	public boolean matches(String keyword) {
		return name.equalsIgnoreCase(keyword);
	}

	public void calculateGrade() {
		if (average >= 90.0)
			grade = "A";
		else if (average >= 80.0)
			grade = "B";
		else
			grade = "F";
	}

	public String getDisplayDetails() {
		return "Name: " + name + " | Average: " + String.format("%.1f", average) + " | Grade: " + grade;
	}
}

class UndergradSearchEnhanced extends SearchableStudentEnhanced {
	public UndergradSearchEnhanced(String name, double s1, double s2, double s3) {
		super(name, s1, s2, s3);
	}
}

class GradSearchEnhanced extends SearchableStudentEnhanced {
	public GradSearchEnhanced(String name, double s1, double s2, double s3) {
		super(name, s1, s2, s3);
	}

	@Override
	public void calculateGrade() {
		grade = (average >= 85.0) ? "Pass" : "Fail";
	}
}

// ENHANCEMENT 1: JAVA2D GRAPHICS HEADER
class SimpleBannerPanel extends JPanel {
	public SimpleBannerPanel() {
		setPreferredSize(new Dimension(650, 55));
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.setColor(new Color(30, 58, 138));
		g2d.fillRect(0, 0, getWidth(), getHeight());
		g2d.setColor(new Color(250, 204, 21));
		g2d.fillOval(20, 12, 30, 30);
		g2d.setColor(Color.WHITE);
		g2d.setFont(new Font("SansSerif", Font.BOLD, 18));
		g2d.drawString("Student Management System", 62, 34);
	}
}

public class StudentManagementEnhancedGUI {
	private static ArrayList<SearchableStudentEnhanced> students = new ArrayList<>();
	private static JLabel statsLabel;

	public static void main(String[] args) {
		JFrame frame = new JFrame("Student Management System - Enhanced");
		frame.setSize(650, 480);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new BorderLayout(10, 10));

		// ENHANCEMENT 2: CUSTOM COLORS & FONTS
		Color lightBg = new Color(240, 244, 248);
		Color navyBlue = new Color(30, 58, 138);
		Font labelFont = new Font("SansSerif", Font.BOLD, 13);
		Font textFont = new Font("SansSerif", Font.PLAIN, 13);
		frame.getContentPane().setBackground(lightBg);

		JPanel topPanel = new JPanel(new BorderLayout(5, 5));
		topPanel.setBackground(lightBg);
		topPanel.add(new SimpleBannerPanel(), BorderLayout.NORTH);

		JPanel inputPanel = new JPanel(new GridLayout(4, 2, 8, 8));
		inputPanel.setBackground(lightBg);
		inputPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

		JLabel nameLabel = new JLabel("Student Name:");
		nameLabel.setFont(labelFont);
		JTextField nameField = new JTextField(20);
		nameField.setFont(textFont);
		JLabel s1Label = new JLabel("Score 1:");
		s1Label.setFont(labelFont);
		JTextField s1Field = new JTextField(5);
		s1Field.setFont(textFont);
		JLabel s2Label = new JLabel("Score 2:");
		s2Label.setFont(labelFont);
		JTextField s2Field = new JTextField(5);
		s2Field.setFont(textFont);
		JLabel s3Label = new JLabel("Score 3:");
		s3Label.setFont(labelFont);
		JTextField s3Field = new JTextField(5);
		s3Field.setFont(textFont);

		inputPanel.add(nameLabel);
		inputPanel.add(nameField);
		inputPanel.add(s1Label);
		inputPanel.add(s1Field);
		inputPanel.add(s2Label);
		inputPanel.add(s2Field);
		inputPanel.add(s3Label);
		inputPanel.add(s3Field);
		topPanel.add(inputPanel, BorderLayout.CENTER);

		JTextArea displayArea = new JTextArea(10, 35);
		displayArea.setEditable(false);
		displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

		JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
		bottomPanel.setBackground(lightBg);
		JPanel buttonPanel = new JPanel(new FlowLayout());
		buttonPanel.setBackground(lightBg);

		JButton addUndergradBtn = styleButton("Add Undergrad", navyBlue, labelFont);
		JButton addGradBtn = styleButton("Add Grad", new Color(13, 148, 136), labelFont);
		JButton viewBtn = styleButton("View Students", new Color(71, 85, 105), labelFont);
		JButton searchBtn = styleButton("Search", new Color(37, 99, 235), labelFont);
		JButton deleteBtn = styleButton("Delete", new Color(220, 38, 38), labelFont);

		buttonPanel.add(addUndergradBtn);
		buttonPanel.add(addGradBtn);
		buttonPanel.add(viewBtn);
		buttonPanel.add(searchBtn);
		buttonPanel.add(deleteBtn);

		// ENHANCEMENT 3: LIVE STATISTICS PANEL
		JPanel statsPanel = new JPanel(new FlowLayout());
		statsPanel.setBackground(new Color(219, 234, 254));
		statsLabel = new JLabel("Total Students: 0   |   Class Average: 0.0%");
		statsLabel.setFont(labelFont);
		statsLabel.setForeground(navyBlue);
		statsPanel.add(statsLabel);

		bottomPanel.add(buttonPanel, BorderLayout.NORTH);
		bottomPanel.add(statsPanel, BorderLayout.SOUTH);

		addUndergradBtn
				.addActionListener(e -> addStudent(frame, nameField, s1Field, s2Field, s3Field, displayArea, false));
		addGradBtn.addActionListener(e -> addStudent(frame, nameField, s1Field, s2Field, s3Field, displayArea, true));

		viewBtn.addActionListener(e -> {
			String list = "";
			for (SearchableStudentEnhanced s : students)
				list += s.getDisplayDetails() + "\n";
			displayArea.setText(list.isEmpty() ? "No students added yet." : list);
		});

		searchBtn.addActionListener(e -> {
			String keyword = nameField.getText().trim();
			if (keyword.isEmpty()) {
				JOptionPane.showMessageDialog(frame, "Enter a student name to search.");
				return;
			}
			String result = "";
			for (SearchableStudentEnhanced s : students)
				if (s.matches(keyword))
					result += s.getDisplayDetails() + "\n";
			displayArea.setText(result.isEmpty() ? "Student not found: " + keyword : result);
		});

		deleteBtn.addActionListener(e -> {
			String keyword = nameField.getText().trim();
			if (keyword.isEmpty()) {
				JOptionPane.showMessageDialog(frame, "Enter a student name to delete.");
				return;
			}
			for (int i = 0; i < students.size(); i++) {
				if (students.get(i).matches(keyword)) {
					students.remove(i);
					displayArea.setText("Deleted student: " + keyword);
					nameField.setText("");
					updateStats();
					return;
				}
			}
			displayArea.setText("Student not found: " + keyword);
		});

		frame.add(topPanel, BorderLayout.NORTH);
		frame.add(displayArea, BorderLayout.CENTER);
		frame.add(bottomPanel, BorderLayout.SOUTH);
		frame.setVisible(true);
	}

	public static void addStudent(JFrame frame, JTextField nameF, JTextField s1F, JTextField s2F, JTextField s3F,
			JTextArea area, boolean isGrad) {
		String name = nameF.getText().trim();
		if (name.isEmpty()) {
			JOptionPane.showMessageDialog(frame, "Please enter a student name.");
			return;
		}
		try {
			double c1 = Double.parseDouble(s1F.getText().trim());
			double c2 = Double.parseDouble(s2F.getText().trim());
			double c3 = Double.parseDouble(s3F.getText().trim());
			SearchableStudentEnhanced s = isGrad ? new GradSearchEnhanced(name, c1, c2, c3)
					: new UndergradSearchEnhanced(name, c1, c2, c3);
			s.calculateGrade();
			students.add(s);
			area.setText("Added: " + s.getDisplayDetails());
			nameF.setText("");
			s1F.setText("");
			s2F.setText("");
			s3F.setText("");
			updateStats();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(frame, "Please enter valid numbers for all scores.");
		}
	}

	public static void updateStats() {
		if (students.isEmpty()) {
			statsLabel.setText("Total Students: 0   |   Class Average: 0.0%");
			return;
		}
		double total = 0;
		for (SearchableStudentEnhanced s : students)
			total += s.getAverage();
		statsLabel.setText("Total Students: " + students.size() + "   |   Class Average: "
				+ String.format("%.1f%%", total / students.size()));
	}

	public static JButton styleButton(String text, Color bgColor, Font font) {
		JButton btn = new JButton(text);
		btn.setBackground(bgColor);
		btn.setForeground(Color.WHITE);
		btn.setFont(font);
		btn.setOpaque(true);
		btn.setBorderPainted(false);
		return btn;
	}
}
