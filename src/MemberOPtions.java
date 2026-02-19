
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MemberOPtions {

    private JFrame frame;
    private JLabel label;
    private JButton b1;
    private JButton b2;
    private JButton b3;
    private JPanel panel;
    private String Name;

    public MemberOPtions()
    {
        this.frame = new JFrame();
        this.label = new JLabel();
        this.b1 = new JButton("Mathematics");
        this.b2 = new JButton("Experimental science");
        this.b3 = new JButton("Physics");
    }

    public void Set(String n)
    {
        this.Name = n;
    }

    public void Options(String name)
    {
        Set(name);

        frame.setSize(700,500);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new FlowLayout(FlowLayout.CENTER,100,50));
		
		JPanel panel = new JPanel();
		panel.setPreferredSize(new Dimension(300,250));
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setLayout(new FlowLayout());
		
		panel.add(b1);
		panel.add(b2);
		panel.add(b3);
		
		frame.add(panel);
		frame.setVisible(true);

    }

}