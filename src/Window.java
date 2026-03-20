import java.awt.*;
import javax.swing.*;

public class Window
{
    private static JFrame frame;
    private static Panel checkPanel;
    private static Panel inputPanel;
    private static Panel outputPanel;
    private static Panel treePanel;

    public Window()
    {
        //initialize Jframe
        frame = new JFrame();
        frame.setTitle("Functional Factorization");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.getContentPane().setBackground(Color.GRAY);
        frame.setLayout(null);

        //initialize checkPanel
        checkPanel = new Panel(50, 50, 500, 120);
        checkPanel.setBorder("CheckList");

        //initialize inputPanel
        inputPanel = new Panel(50, 190, 500, 400);
        inputPanel.setBorder("Input");

        //initialize outputPanel
        outputPanel = new Panel(600, 50, 750, 200);
        outputPanel.setBorder("Output");

        //initialize treePanel
        treePanel = new Panel(600, 270, 750, 500);
        treePanel.setBorder("Tree Model");

        frame.add(checkPanel.getPanel());
        frame.add(inputPanel.getPanel());
        frame.add(outputPanel.getPanel());
        frame.add(treePanel.getPanel());
    }

    public static void addToCheckPanel(JComponent c)
    {
        checkPanel.addToPanel(c);
    }

    public static void addToInputPanel(JComponent c)
    {
        inputPanel.addToPanel(c);
    }

    public static void addToOutputPanel(JComponent c)
    {
        outputPanel.addToPanel(c);
    }

    public static void addToTreePanel(JComponent c)
    {
        treePanel.addToPanel(c);
        treePanel.repaintPanel();
    }

    public static void setFrameVisible(boolean b)
    {
        frame.setVisible(b);
    }
}
