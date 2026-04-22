package posjavaproject.Entity;

import java.awt.Color;
import java.awt.Font;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ButtonPanel extends JPanel {

    GridBagConstraints gbc = new GridBagConstraints();
    //Buttons
    JButton callBtn, upStarisBtn;
    JButton btn0, cashBtn;
    JTextField MoneyField;
    Font fontTextField = new Font(Font.SERIF, Font.BOLD, 20);
    String[] digitButton = {"1", "2", "3", "x", "4", "5", "6", "7", "8", "9"};
    int x = 0;
    int y = 2;

    public ButtonPanel() {

        setLayout(new GridBagLayout());
//        setPreferredSize(new Dimension(300,400));
        gbc.fill = GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.ipady = 20;
        //button of the button Panel
        callBtn = new JButton("Call");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        callBtn.setFocusable(false);
        add(callBtn, gbc);
        upStarisBtn = new JButton("UpStaris");
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        upStarisBtn.setFocusable(false);
        add(upStarisBtn, gbc);
        //textfield
        MoneyField = new JTextField();
        MoneyField.setFont(fontTextField);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 4;
        add(MoneyField, gbc);
        for(String digitValue: digitButton){
            JButton digitButton = new JButton(digitValue);
            if("x".contains(digitValue)){
                digitButton.setBackground(Color.red);
            }
            if (x != 4 && y != 5) {
                gbc.gridx = x;
                gbc.gridy = y;
                gbc.gridwidth = 1;
                digitButton.setFocusable(false);
                add(digitButton, gbc);
                x++;
                if (x == 4) {
                    y++;
                    x = 0;
                }

            }
            digitButton.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();
                }
            });
        }
//        for (int i = 0; i < digitButton.length; i++) {
//            String digitValue = digitButton[i];
//            JButton digitButton = new JButton(digitValue);
//            if("x".contains(digitValue)){
//                digitButton.setBackground(Color.red);
//            }
//            if (x != 4 && y != 5) {
//                gbc.gridx = x;
//                gbc.gridy = y;
//                gbc.gridwidth = 1;
//                digitButton.setFocusable(false);
//                add(digitButton, gbc);
//                x++;
//                if (x == 4) {
//                    y++;
//                    x = 0;
//                }
//
//            }
//        }
        btn0 = new JButton("0");
        gbc.gridx = 2;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        btn0.setFocusable(false);
        add(btn0, gbc);
        cashBtn = new JButton("Cash");
        cashBtn.setFocusable(false);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 4;
        cashBtn.setBackground(Color.green);
        add(cashBtn, gbc);
    }
}
