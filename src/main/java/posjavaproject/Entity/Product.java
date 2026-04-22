package posjavaproject.Entity;

import java.awt.Dimension;
import javax.swing.JButton;

public class Product {

    private String name;
    private double price;
    private int count;
    private String categores;

    public Product(String name, double price, int count, String categores) {

        this.name = name;
        this.price = price;
        this.count = count;
        this.categores = categores;

    }

    public Product(String name, double price, String categores) {
        this.name = name;
        this.price = price;
        this.count = 1;
        this.categores = categores;

    }

    public String getPName() {
        return name;
    }

    public void setPName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getCategores() {
        return categores;
    }

    public void setCategores(String categores) {
        this.categores = categores;
    }

}
