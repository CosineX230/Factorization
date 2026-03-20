import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class Input implements ActionListener
{
    private static JButton button;
    private static JTextField input1;
    private static JTextField input2;
    private static int selected;

    public Input()
    {
        button = new JButton();
        button.setBounds(300, 40, 40, 40);
        button.setBackground(Color.ORANGE);
        button.setEnabled(true);
        button.setVisible(false);
        button.addActionListener(this);

        input1 = new JTextField();
        input1.setBounds(50, 50, 200, 50);
        input1.setFont(new Font("Font1", Font.PLAIN, 24));
        input1.setEnabled(true);
        input1.setVisible(false);

        input2 = new JTextField();
        input2.setBounds(50, 150, 200, 50);
        input2.setFont(new Font("Font1", Font.PLAIN, 24));
        input2.setEnabled(true);
        input2.setVisible(false);
    }

    public static void setInputs(boolean b2)
    {
        input1.setVisible(true);
        input2.setVisible(b2);
        button.setVisible(true);
    }

    public static void setTexts()
    {
        input1.setText("");
        input2.setText("");
    }

    public static void setSelected(int s)
    {
        selected = s;
    }

    public static JTextField getInput1()
    {
        return input1;
    }

    public static JTextField getInput2()
    {
        return input2;
    }

    public static JButton getButton()
    {
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try
        {
            int number1 = Integer.parseInt(input1.getText());
            int number2 = 0;
            ArrayList<Integer> list1 = MathFunc.findPrimeFactors(number1);
            if(input2.isVisible())
            {
                number2 = Integer.parseInt(input2.getText());
                if(number1 <= 0 || number2 <= 0)
                {
                    throw new NumberFormatException();
                }
                ArrayList<Integer> list2 = MathFunc.findPrimeFactors(number2);
                if(selected == 3)
                {
                    String s = "GCF: ";
                    int i = MathFunc.findGCF(list1, list2);
                    s = s + i;
                    Output.setSingleField(s, false);
                    Output.disableField(false);
                    TreeHelper.disableTree();
                }
                else if(selected == 4)
                {
                    String s = "LCM: ";
                    int i = MathFunc.findLCM(list1, list2);
                    s = s + i;
                    Output.setSingleField(s, false);
                    Output.disableField(false);
                    TreeHelper.disableTree();
                }
            }
            else
            {
                if(number1 <= 0)
                {
                    throw new NumberFormatException();
                }
                //case for prime factors selected
                if(selected == 1)
                {
                    //prime factors displayed
                    String s1 = "Prime Factors: ";
                    for(Integer i : list1)
                    {
                        s1 = s1 + i + ", ";
                    }

                    //multiplicity factors displayed
                    String s2 = "Multiplicity Factors: ";
                    ArrayList<Pair> listM = MathFunc.findMultiplicity(list1);
                    for(Pair p : listM)
                    {
                        String tempM = "" + p.getMultiplicity();
                        String tempP = "" + p.getPrime();
                        s2 = s2 + "(" + tempP + "^^" + tempM + ")";
                    }
                    Output.setFactorsFields(s1.substring(0, s1.length() - 2), s2);
                    
                    //tree displayed
                    TreeHelper.buildTree(number1);

                    Output.disableField(true);

                }
                else if(selected == 2)
                {
                    String s = "Square Root: ";
                    int i = MathFunc.findSquareRoot(list1);
                    s = s + i;
                    if(i == 0)
                    {
                        s = "Not a perfect square";
                    }
                    Output.setSingleField(s, false);
                    Output.disableField(false);
                    TreeHelper.disableTree();
                }
            }
        }
        catch(NumberFormatException ex)
        {
            Output.setSingleField("Invalid input. Please enter a 32 bit integer greater than 0", true);
        }
    }
}
