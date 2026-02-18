
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Main {

    public static void main(String[] args) {
        
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setTitle("gLiberary");
        frame.setSize(700,500);
        frame.getContentPane().setBackground(Color.GRAY);

        JLabel label = new JLabel();
        label.setText("Please choose the knowledge you want:");
        label.setBounds(150, 50, 400, 50);
        label.setHorizontalTextPosition(JLabel.CENTER);
		label.setVerticalTextPosition(JLabel.TOP);
		label.setForeground(new Color(0x00FF00));
		label.setFont(new Font("MV Boli",Font.PLAIN,20));

        frame.add(label);
        frame.setVisible(true);
    }

}
