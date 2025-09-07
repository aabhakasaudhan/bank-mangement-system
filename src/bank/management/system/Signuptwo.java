package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Signuptwo extends JFrame implements   ActionListener {
    JTextField aadhar,pan;
    JButton next;
    JRadioButton syes,sno,cyes,cno;
    JComboBox religion,category,income,occupation,education;
    String formno;
    Signuptwo(String formno){
        this.formno=formno;
        setLayout(null);

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");



        JLabel additionaldetails=new JLabel("Page-2: Additional Details");
        additionaldetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionaldetails.setBounds(290,80,400,30);
        add(additionaldetails);

        JLabel rel=new JLabel("Religion:");
        rel.setFont(new Font("Raleway",Font.BOLD,20));
        rel.setBounds(100,140,100,30);
        add(rel);

        String valReligion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        religion=new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);

        JLabel cate=new JLabel("Category:");
        cate.setFont(new Font("Raleway",Font.BOLD,20));
        cate.setBounds(100,190,200,30);
        add(cate);


        String valcategory[]={"General","OBC","SC","ST"};
        category=new JComboBox(valcategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);

        JLabel inc=new JLabel("Income:");
        inc.setFont(new Font("Raleway",Font.BOLD,20));
        inc.setBounds(100,240,200,30);
        add(inc);

        String incomecategory[]={"Null","<1,50,000","<2,50,000","5,00,000","Upto 10,00,000"};
        income=new JComboBox(incomecategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.WHITE);
        add(income);

        JLabel edu=new JLabel("Educational :");
        edu.setFont(new Font("Raleway",Font.BOLD,20));
        edu.setBounds(100,290,200,30);
        add(edu);

        JLabel quali=new JLabel("Qualification:");
        quali.setFont(new Font("Raleway",Font.BOLD,20));
        quali.setBounds(100,315,200,30);
        add(quali);

        String educationalValues[]={"Non-Graduation","Graduation","Post-Graduation","Doctrate","Others"};
        education=new JComboBox(educationalValues);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.WHITE);
        add(education);

        JLabel occup=new JLabel("Occupation:");
        occup.setFont(new Font("Raleway",Font.BOLD,20));
        occup.setBounds(100,390,200,30);
        add(occup);

        String occupationValues[]={"Salaried","Self-Employed","Bussiness","Student","Retired","Others"};
        occupation=new JComboBox(occupationValues);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);


        JLabel panno=new JLabel("Pan Number:");
        panno.setFont(new Font("Raleway",Font.BOLD,20));
        panno.setBounds(100,440,200,30);
        add(panno);

        pan=new JTextField();
        pan.setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300,440,400,30);
        add(pan);

        JLabel aadharno=new JLabel("Aadhar Number:");
        aadharno.setFont(new Font("Raleway",Font.BOLD,20));
        aadharno.setBounds(100,490,200,30);
        add(aadharno);

        aadhar=new JTextField();
        aadhar.setFont(new Font("Raleway",Font.BOLD,14));
        aadhar.setBounds(300,490,400,30);
        add(aadhar);

        JLabel senior=new JLabel("Senior Citizen:");
        senior.setFont(new Font("Raleway",Font.BOLD,20));
        senior.setBounds(100,540,200,30);
        add(senior);

        syes=new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno=new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup seniorgroup= new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);


        JLabel pin=new JLabel("Existing Account:");
        pin.setFont(new Font("Raleway",Font.BOLD,20));
        pin.setBounds(100,590,200,30);
        add(pin);

        cyes=new JRadioButton("Yes");
        cyes.setBounds(300,590,100,30);
        cyes.setBackground(Color.WHITE);
        add(cyes);

        cno=new JRadioButton("No");
        cno.setBounds(450,590,100,30);
        cno.setBackground(Color.WHITE);
        add(cno);

        ButtonGroup existinggroup= new ButtonGroup();
        existinggroup.add(cyes);
        existinggroup.add(cno);


        next =new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE );

        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String sreligion=(String)religion.getSelectedItem();
        String scategory=(String)category.getSelectedItem();
        String sincome=(String)income.getSelectedItem();
        String seducation=(String)education.getSelectedItem();
        String soccupation=(String)occupation.getSelectedItem();
        String seniorcitizen=null;
        if(syes.isSelected()){
            seniorcitizen="Yes";
        }
        else if(sno.isSelected()){
            seniorcitizen="No";
        }
        String existingaccount=null;
        if(cyes.isSelected()){
            existingaccount="Yes";
        }
        else if(cno.isSelected()){
            existingaccount="No";
        }
        String span=pan.getText();
        String saadhar=aadhar.getText();



        try {
                Conn c = new Conn();
                String query = "insert into signuptwo Values('" + formno + "','" + sreligion + "','" + scategory + "','" + sincome + "','" + seducation + "','" + soccupation + "','" + span + "','" + saadhar + "','" + seniorcitizen + "','" + existingaccount + "')";
                c.s.executeUpdate(query);

                setVisible(false);
                new Signupthree(formno).setVisible(true);
            }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[]args)
    {
        new Signuptwo("");
    }
}