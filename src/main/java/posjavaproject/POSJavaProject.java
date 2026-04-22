package posjavaproject;

//import java.awt.HeadlessException;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import posjavaproject.Entity.ButtonPanel;
import posjavaproject.Entity.Product;
import posjavaproject.Entity.ProductPanel;
//import posjavaproject.Entity.Products;

public class POSJavaProject extends JFrame {

    //Main Panel
    JPanel leftPanel;

    //Panel inside the leftPanel
    JPanel cartPanel;
    ButtonPanel btnPanel;
    ProductPanel productPanel;
    //textcartPanel
    JTextArea cartText;
    JScrollPane scrollcart;
    String[] columns = {"Data","Count", "Price"};
    public static DefaultTableModel model;
    //Grid Bag Constrains
    public POSJavaProject() {
        super("POS System");

        setSize(700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        //Create the main panel
        //LeftPanel
        leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(300, 700));
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBackground(Color.red);
        //Panel inside the leftPanel
        //CartPanel
        cartPanel = new JPanel();//
        cartPanel.setBackground(Color.green);//
        cartPanel.setPreferredSize(new Dimension(300, 1000));//
        cartPanel.setLayout(new BorderLayout());//
        //CartText
        //Switch to table have a three column //data //count //price
        //Each object your add to the cart should take a one row 
         model = new DefaultTableModel(columns,0);
        
        JTable carTable = new JTable(model);

        // Enable automatic line wrapping
//                        cartText.setLineWrap(true);
        // Ensure wrapping happens at word boundaries
//                        cartText.setWrapStyleWord(true);
        //ScrollPanelCart
        scrollcart = new JScrollPane(carTable);
//                        scrollcart.setLayout(new BorderLayout());
        scrollcart.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //Add the textArea to the CartPanel
        cartPanel.add(scrollcart, BorderLayout.CENTER);//
        leftPanel.add(cartPanel, BorderLayout.CENTER);
        //buttonPanel

        btnPanel = new ButtonPanel();
        //the leftPanel
        leftPanel.add(btnPanel, BorderLayout.SOUTH);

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
        add(leftPanel, BorderLayout.WEST);
//        add(rightPanel,BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        POSJavaProject pos = new POSJavaProject();
    }
}
