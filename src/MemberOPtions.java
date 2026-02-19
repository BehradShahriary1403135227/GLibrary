
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MemberOPtions {

    protected String Name;

    public MemberOPtions()
    {
        this.Name = "";
    }

    public void Set(String n)
    {
        this.Name = n;
    }

    public void Options(String name)
    {
        Set(name);

        JFrame frame = new JFrame();
        frame.setTitle(this.Name);
        frame.setSize(700,500);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new FlowLayout(FlowLayout.CENTER,20,100));
		
        JLabel label = new JLabel();
        label.setText("Hello" + this.Name + ".Please select the knowledge you want:");

        JPanel panel1 = new JPanel();
        panel1.setPreferredSize(new Dimension(300,250));
        panel1.setBackground(Color.LIGHT_GRAY);

        JPanel panel2 = new JPanel();
        panel2.setPreferredSize(new Dimension(300,250));
        panel2.setBackground(Color.LIGHT_GRAY);

        JButton b1 = new JButton("Mathematic");
        JButton b2 = new JButton("Exprimental sience");
        JButton b3 = new JButton("Physics");
        JButton b4 = new JButton("Chemistry");
        JButton b5 = new JButton("Technology");
        JButton b6 = new JButton("philosophy");
        JButton b7 = new JButton("History");
        JButton b8 = new JButton("Art");

		panel1.add(b1);
		panel1.add(b2);
		panel1.add(b3);
        panel1.add(b4);
        panel1.add(b5);
        panel1.add(b6);
        panel1.add(b7);
        panel1.add(b8);
		
		frame.add(panel1);
        frame.add(panel2);
		frame.setVisible(true);

    }

}