package employee.management.system;

// Replaced external JDateChooser with a plain JTextField to avoid external dependency

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class ADDEmployee extends JFrame implements ActionListener {
    Random rand = new Random();
    int number = rand.nextInt(99999999);

    JTextField tname, tfname, taddress, tphone, taadhar, temail, tsalary, tdesignation;
    JLabel tempid;
    JTextField tdob;

    JComboBox Boxeducation;

    JButton add, back;

    ADDEmployee(){
        getContentPane().setBackground(new Color(163,255,188));

        JLabel heading = new JLabel("Add Employee Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);


        JLabel lblName = new JLabel("Name");
        lblName.setBounds(50,150,150,30);
        lblName.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblName);

        tname = new JTextField();
        tname.setBounds(200,150,180,30);
        tname.setBackground(new Color(177,252,197));
        add(tname);

        JLabel lblFName = new JLabel("Father Name");
        lblFName.setBounds(450,150,150,30);
        lblFName.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblFName);

        tfname = new JTextField();
        tfname.setBounds(620,150,180,30);
        tfname.setBackground(new Color(177,252,197));
        add(tfname);

        JLabel lbldob = new JLabel("Date Of Birth");
        lbldob.setBounds(50,200,150,30);
        lbldob.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lbldob);

    // Simple text field for date of birth (format: YYYY-MM-DD or any preferred format)
    tdob = new JTextField();
    tdob.setBounds(200,200,180,30);
    tdob.setBackground(new Color(177,252,197));
    add(tdob);


        JLabel lblsalary = new JLabel("Salary");
        lblsalary.setBounds(450,200,150,30);
        lblsalary.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblsalary);

        tsalary = new JTextField();
        tsalary.setBounds(620,200,180,30);
        tsalary.setBackground(new Color(177,252,197));
        add(tsalary);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(50,250,150,30);
        lblAddress.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblAddress);

        taddress = new JTextField();
        taddress.setBounds(200,250,180,30);
        taddress.setBackground(new Color(177,252,197));
        add(taddress);

        JLabel lblPhone = new JLabel("Phone" );
        lblPhone.setBounds(450,250,150,30);
        lblPhone.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblPhone);

        tphone=new JTextField();
        tphone.setBounds(620,250,180,30);
        tphone.setBackground(new Color(177,252,197));
        add(tphone);

        JLabel lblEmail = new JLabel("Eamil");
        lblEmail.setBounds(50,300,150,30);
        lblEmail.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblEmail);

        temail = new JTextField();
        temail.setBounds(200,300,180,30);
        temail.setBackground(new Color(177,252,197));
        add(temail);

        JLabel lblEducation= new JLabel("Highest Qualification" );
        lblEducation.setBounds(450,300,150,30);
        lblEducation.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblEducation);

        String Qualification[]={"select","BBA","B.Tech","BCA","BA","BSC","B.COM","MBA","MCA","MA","MTech","MSC","PHD"};
         Boxeducation = new JComboBox(Qualification);
         Boxeducation.setBackground(new Color(177,252,197));
         Boxeducation.setBounds(620,300,180,30);
         add(Boxeducation);


        JLabel lblAadhar = new JLabel("Aadhar Number");
        lblAadhar.setBounds(450,350,150,30);
        lblAadhar.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblAadhar);

        taadhar = new JTextField();
        taadhar.setBounds(620,350,180,30);
        taadhar.setBackground(new Color(177,252,197));
        add(taadhar);

        JLabel lblEmpid = new JLabel("Employee ID");
        lblEmpid.setBounds(50,400,150,30);
        lblEmpid.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblEmpid);

        tempid = new JLabel(""+number);
        tempid.setBounds(200,400,180,30);
        tempid.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        tempid.setForeground(Color.RED);
        add(tempid);

        JLabel lblDesignation = new JLabel("Designation:");
        lblDesignation.setBounds(50,350,150,30);
        lblDesignation.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lblDesignation);

        tdesignation = new JTextField();
        tdesignation.setBounds(200,350,180,30);
        tdesignation.setBackground(new Color(177,252,197));
        add(tdesignation);

        add=new JButton("ADD");
        add.setBounds(250,550,150,40);
        add.setBackground(Color.black);
        add.setForeground(Color.white);
        add.addActionListener(this);
        add(add);

        back=new JButton("BACK");
        back.setBounds(450,550,150,40);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        setSize(900,700);
      setLayout(null);
      setVisible(true);;
      setLocation(300,50);
    }
    public  void actionPerformed(ActionEvent e){
        if(e.getSource()==add) {
            String name = tname.getText();
            String fname = tfname.getText();
            String address = taddress.getText();
            String phone = tphone.getText();
            String email = temail.getText();
            String salary = tsalary.getText();
            String aadhar = taadhar.getText();
            // Read DOB from the plain text field
            String dob = tdob.getText();
            String designation = tdesignation.getText();
            String empID = tempid.getText();
            String education = (String) Boxeducation.getSelectedItem();

            try {
                conn c = new conn();
                String query = "insert into employee values('" + name + "','" + fname + "','" + dob + "','" + salary + "','" + address + "','" + phone + "','" + email + "','" + education + "','" + designation + "','" + aadhar + "','" + empID + "')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Employee Added Successfully");
                setVisible(false);
                new Main();
            } catch (Exception E) {
                E.printStackTrace();
            }
        }else {
            setVisible(false);
            new Main();
        }
    }
    public static void main(String[] args) {
     new ADDEmployee();
    }
}
