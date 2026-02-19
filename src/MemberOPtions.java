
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
        this.b1 = new JButton();
        this.b2 = new JButton();
        this.b3 = new JButton();
    }

    public void Set(String n)
    {
        this.Name = n;
    }

    public void Options(String name)
    {
        Set(name);

        this.frame.setLayout(null);
        this.frame.setTitle(this.Name);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setSize(700,500);
        frame.setVisible(true);

    }

}