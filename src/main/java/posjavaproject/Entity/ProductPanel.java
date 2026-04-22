
package posjavaproject.Entity;


import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import posjavaproject.POSJavaProject;


public class ProductPanel extends JPanel {
    
    public ProductPanel(){
        //setup the main product panel
        
        setLayout(new GridLayout(3, 3, 10, 10)); 
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
//        bottomPanel = new JPanel();
//        bottomPanel.setBackground(Color.YELLOW);
//        add(bottomPanel);    
        
        
    }
    public void addProdcutButton(Product product){
        String buttonText = "<html><center>" + product.getPName() +"<br>"+ product.getPrice()+"JD</center></htm>";
        JButton btn = new JButton(buttonText);
        
        //btn styles
        btn.setPreferredSize(new Dimension(120,80));
        btn.setFont(new Font("Arial",Font.BOLD, 14));
        btn.setBackground(new Color(173,216,230));
        btn.setFocusable(false);
        btn.setFocusPainted(false);
        
        btn.addActionListener(e ->{
            Object[] rowData = {product.getPName(),product.getCount(),product.getPrice()};
//            POSJavaProject.model.addRow(rowData);
        });
        this.add(btn);
        this.revalidate();
        this.repaint();
    }
}
