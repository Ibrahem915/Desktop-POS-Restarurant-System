package posjavaproject;

//import java.awt.HeadlessException;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import leftPanel.ButtonPanel;
import posjavaproject.Entity.Product;
import posjavaproject.Entity.ProductPanel;
//import posjavaproject.Entity.Products;

public class POSJavaProject extends JFrame {

    //Main Panel
    JPanel mainPanel;
    ProductPanel productPanel;
    public POSJavaProject() {
        super("POS System");

        setSize(700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        //Create the main panel
        mainPanel = new JPanel();
        
        












        productPanel = new ProductPanel();

        Product p1 = new Product("Burger", 2.50, "وجبات");
        Product p2 = new Product("Shawarma Duble", 2.50, "وجبات");
        Product p3 = new Product("Shawarma", 2.50, "وجبات");
        Product p4 = new Product("Shawarma", 2.50, "وجبات");
        Product p5 = new Product("Shawarma", 2.50, "وجبات");
        productPanel.addProdcutButton(p1);
        productPanel.addProdcutButton(p2);
        productPanel.addProdcutButton(p3);
        productPanel.addProdcutButton(p4);
        productPanel.addProdcutButton(p5);
        //Adding for the frame
        add(productPanel, BorderLayout.CENTER);


        setVisible(true);
    }

    public static void main(String[] args) {
        POSJavaProject pos = new POSJavaProject();
    }
}
