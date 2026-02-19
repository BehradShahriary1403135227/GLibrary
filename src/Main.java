import java.awt.Color;
import java.awt.Font;
import java.io.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Main {

    public static void main(String[] args)throws FileNotFoundException {
        //--------------------- set JFrame -------------------//
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setTitle("gLiberary");
        frame.setSize(700,500);
        frame.getContentPane().setBackground(Color.GRAY);
        //--------------------- set JFrame -------------------//

        //--------------------- set JLabel -------------------//
        JLabel label = new JLabel();
        label.setText("Please enter your name and ID:");
        label.setBounds(200, 50, 500, 100);
        label.setHorizontalTextPosition(JLabel.CENTER);
		label.setVerticalTextPosition(JLabel.TOP);
		label.setForeground(new Color(0x123456));
        label.setFont(new Font("normal",Font.BOLD,20));//////Font changed
        //--------------------- set JLabel -------------------//

        //--------------------- set JTextField -------------------//
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(200,150,100,30);

        JTextField nameField = new JTextField();
        nameField.setBounds(300,150,150,30);

        JLabel idLabel = new JLabel("ID:");
    idLabel.setBounds(200,200,100,30);

    JTextField idField = new JTextField();
    idField.setBounds(300,200,150,30);
    //--------------------- set JTextField -------------------//

    //--------------------- set JButton -------------------//
    JButton button = new JButton();
    button.setText("continue");
    button.setBounds(250,250,100,50);
    button.addActionListener(e ->{
    
    String name = nameField.getText();
    String ID = idField.getText();
    try{
    File file = new File("D:\\Downloads\\Member no "+ID+".txt");
    PrintWriter outfile = new PrintWriter(file);
    outfile.print("Membername: "+name);
    outfile.print("\nMember ID: "+ID);
    outfile.close();
    frame.dispose();
    MemberOPtions M = new MemberOPtions();
    M.Options(name);
            } catch (FileNotFoundException ex) {
                ex.printStackTrace();

    }});
    //--------------------- set JButton -------------------//


    //--------------------- set Options ------------------//
    frame.add(label);
    frame.add(nameLabel);
    frame.add(nameField);
    frame.add(idLabel);
    frame.add(idField);
    frame.add(button);
    frame.setVisible(true);
    //--------------------- set Options -----------------//
    }

}
