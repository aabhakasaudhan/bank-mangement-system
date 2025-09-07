package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener //jframe is  a class of swing&basicallly handles the action for example button is clicked
{
    JButton login, signup, clear;//define the button globally
    JTextField cardTextField;//define the text fields globally
    JPasswordField pinTextField;

    Login() {
        setTitle("AUTOMATED TELLER MACHINE");//sets the title

        setLayout(null);//cause by default it is set to border layout which posts it into center so here the custom layout is set to null

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));//it grabs the icon from the folder
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);//sets the height of the icon but it is converted into image not the icon
        ImageIcon i3 = new ImageIcon(i2);//it is then converted back into the icon
        JLabel label = new JLabel(i3);//it puts the icon  in the label
        label.setBounds(70, 10, 100, 100);//the location is set of the icon
        add(label);//and the label is then added to the frame or the screen

        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(200, 40, 400, 40);//set the location of text in the frame
        add(text);//text is added to the frame

        JLabel cardno = new JLabel("CARD NO.:");
        cardno.setFont(new Font("Raleway", Font.BOLD, 28));
        cardno.setBounds(120, 150, 150, 30);//set the location of text in the frame
        add(cardno);//text is added to the frame

        cardTextField = new JTextField();//sets the field to write the card no
        cardTextField.setBounds(300, 150, 230, 30);
        cardTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(cardTextField);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setBounds(120, 220, 250, 30);//set the location of text in the frame
        add(pin);//text is added to the frame

        pinTextField = new JPasswordField();//sets the button for the pin to write it
        pinTextField.setBounds(300, 220, 230, 30);
        pinTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(pinTextField);

        login = new JButton("SIGN IN");//the button for login is set
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 230, 30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);

        getContentPane().setBackground(Color.white);//the background color is set to white

        setSize(800, 480);//sets the frame size
        setVisible(true);
        setLocation(350, 200);//sets the location at which the frame will be opened
    }

    public void actionPerformed(ActionEvent ae) {
        //for the interface actionlistener
        if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");

        } else if (ae.getSource() == login) {
            Conn conn = new Conn();
            String cardnumber = cardTextField.getText();
            String pinnumber = pinTextField.getText();
            String query = "select * from login where cardnumber='" + cardnumber + "' and pin='" + pinnumber + "'";

            try {
                ResultSet rs = conn.s.executeQuery(query);
                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                }
                else {
                    JOptionPane.showMessageDialog(null,"Incorrect Card or Pin Number");
                }
            } catch (Exception e) {
                System.out.println(e);
            }

        } else if (ae.getSource() == signup) {
            setVisible(false);
            new Signupone().setVisible(true);
            //closes the login frame and opens the signup frame
        }
    }
    public static void main(String[] args) {
        new Login();//so basically as class is run , the frame is displayed and the constructor is called
    }
}

