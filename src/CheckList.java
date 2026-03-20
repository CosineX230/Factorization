import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CheckList implements ActionListener
{
    private static JButton button;
    private static CheckBox box1;
    private static CheckBox box2;
    private static CheckBox box3;
    private static CheckBox box4;

    public CheckList()
    {
        //initialize checklist
        button = new JButton();
        button.setBounds(300, 40, 40, 40);
        button.setEnabled(true);
        button.setBackground(Color.ORANGE);
        button.setVisible(true);
        button.addActionListener(this);

        box1 = new CheckBox("Prime Factorization", 50, 20, 200, 20);
        box1.getBox().addActionListener((ActionEvent e) -> {
            box1.select(true);
            box2.select(false);
            box3.select(false);
            box4.select(false);
        });

        box2 = new CheckBox("Square Root", 50, 40, 200, 20);
        box2.getBox().addActionListener((ActionEvent e) -> {
            box2.select(true);
            box1.select(false);
            box3.select(false);
            box4.select(false);
        });

        box3 = new CheckBox("Greatest Common Factor", 50, 60, 200, 20);
        box3.getBox().addActionListener((ActionEvent e) -> {
            box3.select(true);
            box1.select(false);
            box2.select(false);
            box4.select(false);
        });

        box4 = new CheckBox("Least Common Multiple", 50, 80, 200, 20);
        box4.getBox().addActionListener((ActionEvent e) -> {
            box4.select(true);
            box1.select(false);
            box2.select(false);
            box3.select(false);
        });
    }

    public static JCheckBox getBox1()
    {
        return box1.getBox();
    }

    public static JCheckBox getBox2()
    {
        return box2.getBox();
    }

    public static JCheckBox getBox3()
    {
        return box3.getBox();
    }

    public static JCheckBox getBox4()
    {
        return box4.getBox();
    }
    public static JButton getButton()
    {
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        //once a box is checked and the button is pressed, the specified inputs are revealed
        Input.setTexts();
        if(box1.isSelected())
        {
            Input.setInputs(false);
            Input.setSelected(1);
        }
        else if(box2.isSelected())
        {
            Input.setInputs(false);
            Input.setSelected(2);
        }
        else if(box3.isSelected())
        {
            Input.setInputs(true);
            Input.setSelected(3);
        }
        else if(box4.isSelected())
        {
            Input.setInputs(true);
            Input.setSelected(4);
        }
    }
}

class CheckBox
{
    private JCheckBox box;
    private boolean selected;

    public CheckBox(String text, int x, int y, int width, int height)
    {
        box = new JCheckBox(text, false);
        box.setVisible(true);
        box.setBounds(x, y, width, height);
        selected = false;
    }

    public boolean isSelected()
    {
        return selected;
    }

    public void select(boolean b)
    {
        selected = b;
        box.setSelected(b);
    }

    public JCheckBox getBox()
    {
        return box;
    }
}