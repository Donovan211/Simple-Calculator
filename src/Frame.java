import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/*
 * Individual attempt for understanding:
 * Unathi Spele
 */

public class Frame extends JFrame 
{
    private final JTextField display;
    private boolean startNewNumber = true;
    private double num1 = 0;
    private String operator = "";

    //constructor
    Frame() 
    {
        this.setTitle("Simple Calculator");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(400, 520);
        this.getContentPane().setBackground(new Color(200, 200, 200));

        //Added padding around entire frame for better spacing
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10)); // top, left, bottom, right padding
        mainPanel.setBackground(new Color(200, 200, 200));
        this.setContentPane(mainPanel);

        //display field styling
        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(new Color(240, 240, 240));
        display.setForeground(Color.BLACK);
        display.setBorder(new EmptyBorder(10, 10, 10, 10)); //inner padding

        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(new BorderLayout());
        displayPanel.setPreferredSize(new java.awt.Dimension(0, 90));
        displayPanel.setBackground(new Color(200, 200, 200));
        displayPanel.add(display, BorderLayout.CENTER);
        mainPanel.add(displayPanel, BorderLayout.NORTH);

        String[] CalcButtons = {
            "7", "8", "9", ".",
            "4", "5", "6", "+",
            "1", "2", "3", "-",
            "0", "×", "÷", "="
        };

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(4, 4, 10, 10)); 
        buttonsPanel.setBackground(new Color(200, 200, 200)); 
        buttonsPanel.setBorder(new EmptyBorder(5, 0, 5, 0)); //Padding between display and buttons

        for (String text : CalcButtons) 
        {
            JButton button = new JButton(text);

            //button font and behaviour
            button.setFont(new Font("Arial", Font.BOLD, 24));
            button.setBorderPainted(true);
            button.setFocusPainted(false);
            button.setContentAreaFilled(true);
            button.setOpaque(true);
            button.setMargin(new Insets(5, 5, 5, 5)); //Even button spacing inside grid

            //Color settings
            if (text.equals("+") || text.equals("-") || text.equals("×") || text.equals("÷") || text.equals("=")) 
            {
                button.setBackground(new Color(60, 60, 60));
                button.setForeground(Color.WHITE);
            } 
            else 
            {
                button.setBackground(Color.BLACK);
                button.setForeground(Color.WHITE);
            }

            button.addActionListener(new ActionListener() 
            {
                @Override
                public void actionPerformed(ActionEvent e) 
                {
                    onButtonClick(button.getText());
                }
            });
            buttonsPanel.add(button);
        }
        
        mainPanel.add(buttonsPanel, BorderLayout.CENTER);

        //Bottom Panel for DEL and AC
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        bottomPanel.setBackground(new Color(200, 200, 200));
        bottomPanel.setBorder(new EmptyBorder(10, 0, 0, 0)); //spacing above bottom row

        JButton delButton = new JButton("DEL");
        delButton.setFont(new Font("Arial", Font.BOLD, 24));
        delButton.setBackground(new Color(255, 140, 0));
        delButton.setForeground(Color.WHITE);
        delButton.setFocusPainted(false);

        delButton.addActionListener(e -> {
            String currentText = display.getText();
            if (currentText.length() > 1) 
            {
                display.setText(currentText.substring(0, currentText.length() - 1));
            } 
            else 
            {
                display.setText("0");
                startNewNumber = true;
            }
        });

        JButton acButton = new JButton("AC");
        acButton.setFont(new Font("Arial", Font.BOLD, 24));
        acButton.setBackground(new Color(255, 140, 0));
        acButton.setForeground(Color.WHITE);
        acButton.setFocusPainted(false);
        acButton.addActionListener(e -> {
            display.setText("0");
            num1 = 0;
            operator = "";
            startNewNumber = true;
        });

        bottomPanel.add(delButton);
        bottomPanel.add(acButton);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void onButtonClick(String text) 
    {
        //Handle numeric input
        if (text.matches("[0-9]")) 
        {
            if (startNewNumber && !display.getText().contains(" ")) 
            {
                display.setText(text);
                startNewNumber = false;
            } 
            else 
            {   
                display.setText(display.getText() + text);
            }
        }
        //Handle decimal point
        else if (text.equals(".")) 
        {
            String[] parts = display.getText().split(" ");
            String lastPart = parts[parts.length - 1];
            if (!lastPart.contains(".")) {
                display.setText(display.getText() + ".");
                startNewNumber = false;
            }
        }
        
        //Operations
        else if (text.equals("+") || text.equals("-") || text.equals("×") || text.equals("÷")) 
        {
            //allows the first number to be negative
            if (text.equals("-") && display.getText().equals("0")) 
            {
                display.setText("-");
                startNewNumber = false;
                return;
            }

            //allows the second number to be negative
            if (text.equals("-") && !operator.isEmpty() && display.getText().trim().endsWith(operator)) 
            {
                display.setText(display.getText() + " -");
                startNewNumber = false;
                return;
            }

            if (operator.isEmpty()) 
            {
                num1 = Double.parseDouble(display.getText());
                operator = text;
                display.setText(display.getText() + " " + operator + " ");
            }
        }
        // Equals
        else if (text.equals("=")) 
        {
            try {
                String[] rawParts = display.getText().trim().split(" ");
                java.util.List<String> partsList = new java.util.ArrayList<>();
                for (String p : rawParts) {
                    if (!p.isEmpty()) partsList.add(p);
                }
                String[] parts = partsList.toArray(new String[0]);

                if (parts.length < 3 || parts[2].equals("-")) return; //prevents crashes

                double firstNum = Double.parseDouble(parts[0]);
                String op = parts[1];
                double secondNum = Double.parseDouble(parts[2]);
                double result = 0;

                switch (op) 
                {
                    case "+": 
                        result = firstNum + secondNum; break;
                    case "-": 
                        result = firstNum - secondNum; break;
                    case "×": 
                        result = firstNum * secondNum; break;
                    case "÷":
                        if (secondNum == 0) 
                        {
                            display.setText("Error");
                            startNewNumber = true;
                            return;
                        }
                        result = firstNum / secondNum;
                        break;
                    default:
                        display.setText("Error");
                        startNewNumber = true;
                        return;
                }

                display.setText(result % 1 == 0 ? String.valueOf((int) result) : String.valueOf(result));
                startNewNumber = true;
                operator = "";
            } 
            catch (NumberFormatException ex) 
            {
                display.setText("Error");
                startNewNumber = true;
            }
        }
    }
}
