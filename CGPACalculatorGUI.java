package cgpa;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

 public class CGPACalculatorGUI {

    private JFrame frame;

    private JTextField nameField;
    private JTextField idField;

    private JTextField course1Field;
    private JTextField course2Field;
    private JTextField course3Field;

    private JTextField credit1Field;
    private JTextField credit2Field;
    private JTextField credit3Field;

    private JComboBox<String> grade1Box;
    private JComboBox<String> grade2Box;
    private JComboBox<String> grade3Box;

    private JLabel resultLabel;

    public CGPACalculatorGUI() {

        // Main Window
        frame = new JFrame("CGPA Calculator");
        frame.setSize(650, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );


        // ================= HEADER =================

        JPanel headerPanel = new JPanel();

        JLabel titleLabel = new JLabel("CGPA CALCULATOR");

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 26)
        );

        titleLabel.setForeground(
            new Color(30, 70, 120)
        );

        headerPanel.add(titleLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);


        // ================= FORM PANEL =================

        JPanel formPanel = new JPanel(
            new BorderLayout(10, 15)
        );


        // ================= STUDENT INFORMATION =================

        JPanel studentPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        studentPanel.setBorder(
            BorderFactory.createTitledBorder(
                "Student Information"
            )
        );

        JLabel nameLabel = new JLabel("Student Name:");

        nameField = new JTextField(15);

        JLabel idLabel = new JLabel("Student ID:");

        idField = new JTextField(12);

        studentPanel.add(nameLabel);
        studentPanel.add(nameField);

        studentPanel.add(idLabel);
        studentPanel.add(idField);

        formPanel.add(
            studentPanel,
            BorderLayout.NORTH
        );


        // ================= COURSE INFORMATION =================

        JPanel courseWrapper = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        JPanel coursePanel = new JPanel(
            new GridLayout(4, 3, 10, 8)
        );

        coursePanel.setBorder(
            BorderFactory.createTitledBorder(
                "Course Information"
            )
        );


        JLabel courseLabel =
            new JLabel("Course Name");

        JLabel creditLabel =
            new JLabel("Credit");

        JLabel gradeLabel =
            new JLabel("Grade");


        courseLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        creditLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        gradeLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );


        coursePanel.add(courseLabel);
        coursePanel.add(creditLabel);
        coursePanel.add(gradeLabel);


        // Grade Options

        String[] grades = {
            "Select Grade",
            "A+",
            "A",
            "A-",
            "B+",
            "B",
            "B-",
            "C+",
            "C",
            "D",
            "F"
        };


        // ================= COURSE 1 =================

        course1Field = new JTextField(15);
        credit1Field = new JTextField(8);
        grade1Box = new JComboBox<>(grades);

        coursePanel.add(course1Field);
        coursePanel.add(credit1Field);
        coursePanel.add(grade1Box);


        // ================= COURSE 2 =================

        course2Field = new JTextField(15);
        credit2Field = new JTextField(8);
        grade2Box = new JComboBox<>(grades);

        coursePanel.add(course2Field);
        course2Field.setToolTipText("Enter course name");

        coursePanel.add(credit2Field);
        coursePanel.add(grade2Box);


        // ================= COURSE 3 =================

        course3Field = new JTextField(15);
        credit3Field = new JTextField(8);
        grade3Box = new JComboBox<>(grades);

        coursePanel.add(course3Field);
        coursePanel.add(credit3Field);
        coursePanel.add(grade3Box);


        courseWrapper.add(coursePanel);

        formPanel.add(
            courseWrapper,
            BorderLayout.CENTER
        );

        mainPanel.add(
            formPanel,
            BorderLayout.CENTER
        );


        // ================= BUTTONS =================

        JPanel southPanel = new JPanel(
            new BorderLayout(5, 5)
        );

        JPanel buttonPanel = new JPanel(
            new FlowLayout(
                FlowLayout.CENTER,
                15,
                5
            )
        );


        JButton calculateButton =
            new JButton("Calculate CGPA");

        JButton clearButton =
            new JButton("Clear");

        JButton exitButton =
            new JButton("Exit");


        calculateButton.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        clearButton.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        exitButton.setFont(
            new Font("Arial", Font.BOLD, 14)
        );


        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);


        // ================= RESULT =================

        JPanel resultPanel = new JPanel();

        resultLabel = new JLabel("CGPA: -");

        resultLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        resultLabel.setForeground(
            new Color(30, 100, 50)
        );

        resultPanel.add(resultLabel);


        southPanel.add(
            buttonPanel,
            BorderLayout.NORTH
        );

        southPanel.add(
            resultPanel,
            BorderLayout.SOUTH
        );

        mainPanel.add(
            southPanel,
            BorderLayout.SOUTH
        );


        // ================= CALCULATE BUTTON =================

        calculateButton.addActionListener(e -> {

            try {

                CGPACalculator calculator =
                    new CGPACalculator();


                // Course 1

                if (!course1Field.getText().trim().isEmpty()) {

                    double credit =
                        Double.parseDouble(
                            credit1Field.getText()
                        );

                    calculator.addCourse(
                        new Course(
                            course1Field.getText(),
                            credit,
                            grade1Box.getSelectedItem().toString()
                        )
                    );
                }


                // Course 2

                if (!course2Field.getText().trim().isEmpty()) {

                    double credit =
                        Double.parseDouble(
                            credit2Field.getText()
                        );

                    calculator.addCourse(
                        new Course(
                            course2Field.getText(),
                            credit,
                            grade2Box.getSelectedItem().toString()
                        )
                    );
                }


                // Course 3

                if (!course3Field.getText().trim().isEmpty()) {

                    double credit =
                        Double.parseDouble(
                            credit3Field.getText()
                        );

                    calculator.addCourse(
                        new Course(
                            course3Field.getText(),
                            credit,
                            grade3Box.getSelectedItem().toString()
                        )
                    );
                }


                // Calculate CGPA

                double cgpa =
                    calculator.calculateCGPA();


                // Display CGPA

                resultLabel.setText(
                    String.format(
                        "CGPA: %.2f",
                        cgpa
                    )
                );


                // ================= CGPA COLOR =================

                Color backgroundColor;


                if (cgpa >= 3.50) {

                    // HIGH CGPA - GREEN

                    backgroundColor =
                        new Color(170, 220, 170);

                    resultLabel.setText(
                        String.format(
                            "CGPA: %.2f - Excellent!",
                            cgpa
                        )
                    );

                }
                else if (cgpa >= 2.50) {

                    // MEDIUM CGPA - YELLOW

                    backgroundColor =
                        new Color(245, 215, 100);

                    resultLabel.setText(
                        String.format(
                            "CGPA: %.2f - Good!",
                            cgpa
                        )
                    );

                }
                else {

                    // LOW CGPA - RED

                    backgroundColor =
                        new Color(235, 160, 160);

                    resultLabel.setText(
                        String.format(
                            "CGPA: %.2f - Needs Improvement",
                            cgpa
                        )
                    );
                }


                // Change GUI Background

                mainPanel.setBackground(
                    backgroundColor
                );

                headerPanel.setBackground(
                    backgroundColor
                );

                formPanel.setBackground(
                    backgroundColor
                );

                studentPanel.setBackground(
                    backgroundColor
                );

                courseWrapper.setBackground(
                    backgroundColor
                );

                coursePanel.setBackground(
                    backgroundColor
                );

                southPanel.setBackground(
                    backgroundColor
                );

                buttonPanel.setBackground(
                    backgroundColor
                );

                resultPanel.setBackground(
                    backgroundColor
                );


            } catch (NumberFormatException ex) {

                resultLabel.setText(
                    "Enter valid credit values!"
                );
            }
        });


        // ================= CLEAR BUTTON =================

        clearButton.addActionListener(e -> {

            nameField.setText("");
            idField.setText("");

            course1Field.setText("");
            credit1Field.setText("");
            grade1Box.setSelectedIndex(0);

            course2Field.setText("");
            credit2Field.setText("");
            grade2Box.setSelectedIndex(0);

            course3Field.setText("");
            credit3Field.setText("");
            grade3Box.setSelectedIndex(0);

            resultLabel.setText("CGPA: -");


            // Return background to normal

            Color normalColor =
                new Color(238, 238, 238);

            mainPanel.setBackground(normalColor);
            headerPanel.setBackground(normalColor);
            formPanel.setBackground(normalColor);
            studentPanel.setBackground(normalColor);
            courseWrapper.setBackground(normalColor);
            coursePanel.setBackground(normalColor);
            southPanel.setBackground(normalColor);
            buttonPanel.setBackground(normalColor);
            resultPanel.setBackground(normalColor);
        });


        // ================= EXIT BUTTON =================

        exitButton.addActionListener(e -> {

            System.exit(0);

        });


        // Show Window

        frame.add(mainPanel);

        frame.setVisible(true);
    }
}