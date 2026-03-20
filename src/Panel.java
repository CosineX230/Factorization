import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;


public class Panel {
    private JPanel panel;

    public Panel(int x, int y, int width, int height)
    {
        panel = new JPanel();
        panel.setBackground(new Color(0, 212, 255));
        panel.setLayout(null);
        panel.setBounds(x, y, width, height);
        panel.setVisible(true);
    }

    public void setBorder(String name)
    {
        TitledBorder border = BorderFactory.createTitledBorder(name);
        border.setTitleFont(new Font("Font 1", 1, 16));
        panel.setBorder(border);
    }

    public JPanel getPanel()
    {
        return panel;
    }

    public void addToPanel(JComponent c)
    {
        panel.add(c);
    }

    public void repaintPanel()
    {
        panel.repaint();
    }
}
