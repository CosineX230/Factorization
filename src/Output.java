import java.awt.*;
import javax.swing.*;

public class Output {
    private static JLabel text;
    private static JTextField factorsField;
    private static JTextField multiField;
    private static JTextField singleField;

    public Output()
    {
        factorsField = new JTextField();
        factorsField.setBounds(50, 50, 650, 40);
        factorsField.setFont(new Font("Font1", Font.PLAIN, 24));
        factorsField.setEditable(false);
        factorsField.setVisible(false);

        multiField = new JTextField();
        multiField.setBounds(50, 100, 650, 40);
        multiField.setFont(new Font("Font1", Font.PLAIN, 24));
        multiField.setEditable(false);
        multiField.setVisible(false);

        singleField = new JTextField();
        singleField.setBounds(50, 50, 200, 40);
        singleField.setFont(new Font("Font1", Font.PLAIN, 24));
        singleField.setEditable(false);
        singleField.setVisible(false);
    }

    public static void setFactorsFields(String text1, String text2)
    {
        factorsField.setText(text1);
        factorsField.setVisible(true);

        multiField.setText(text2);
        multiField.setVisible(true);
    }

    public static void setSingleField(String text, boolean error)
    {
        singleField.setText(text);
        singleField.setVisible(true);
        if(error)
        {
            singleField.setSize(650, 40);
        }
        else
        {
            singleField.setSize(300, 40);
        }
    }

    public static void disableField(boolean factors)
    {
        if(factors)
        {
            singleField.setText("");
            singleField.setVisible(false);
        }
        else
        {
            factorsField.setText("");
            factorsField.setVisible(false);

            multiField.setText("");
            multiField.setVisible(false);
        }
    }

    public static JTextField getFactorsField()
    {
        return factorsField;
    }

    public static JTextField getMultiField()
    {
        return multiField;
    }

    public static JTextField getSingleField()
    {
        return singleField;
    }
}
