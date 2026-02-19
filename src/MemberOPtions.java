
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
		frame.setLayout(new FlowLayout(FlowLayout.LEFT,100,50));
		
        JLabel label = new JLabel();
        label.setText("Hello" + this.Name + ".Please select the knowledge you want:");

        frame.setLayout(new FlowLayout(FlowLayout.RIGHT,100,50));
        JPanel panel1 = new JPanel();
		panel1.setPreferredSize(new Dimension(300,250));
		panel1.setBackground(Color.LIGHT_GRAY);
		panel1.setLayout(new FlowLayout());

        frame.setLayout(new FlowLayout(FlowLayout.RIGHT,100,50));
        JPanel panel2 = new JPanel();
		panel2.setPreferredSize(new Dimension(300,250));
		panel2.setBackground(Color.LIGHT_GRAY);
		panel2.setLayout(new FlowLayout());

        JButton b1 = new JButton("Mathematic");
        JButton b2 = new JButton("Exprimental sience");
        JButton b3 = new JButton("Physics");

		panel1.add(b1);
		panel1.add(b2);
		panel1.add(b3);
		
		frame.add(panel1);
		frame.setVisible(true);

    }

}