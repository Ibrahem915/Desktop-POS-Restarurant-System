
package leftPanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JPanel;

public class LeftPanel extends JPanel {

    public LeftPanel() {
        setPreferredSize(new Dimension(300, 700));
        setLayout(new BorderLayout());
        setBackground(Color.red);
    }
    
}
