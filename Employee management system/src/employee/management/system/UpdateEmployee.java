package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateEmployee extends JFrame implements ActionListener {

    JTextField teducation, tfname, taddress, tphone, temail, tsalary, tdesignation;
    JLabel tempid;

    JButton add, back;

    String number;

    UpdateEmployee(String number) {

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/home.png"));
        Image i2=i1.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        img.setBounds(0,0,1120,630);
        add(img);

        this.number = number;
        getContentPane().setBackground(new Color(163, 255, 188));

        JLabel heading = new JLabel("Add Employee Details");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);


        JLabel lblName = new JLabel("Name");
        lblName.setBounds(50, 150, 150, 30);
        lblName.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblName);

        JLabel tname = new JLabel();
        tname.setBounds(200, 150, 180, 40);
        tname.setBackground(new Color(177, 252, 197));
        add(tname);

        JLabel lblFName = new JLabel("Father Name");
        lblFName.setBounds(450, 150, 150, 30);
        lblFName.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblFName);

        tfname = new JTextField();
        tfname.setBounds(620, 150, 180, 30);
        tfname.setBackground(new Color(177, 252, 197));
        add(tfname);

        JLabel lbldob = new JLabel("Date Of Birth");
        lbldob.setBounds(50, 200, 150, 30);
        lbldob.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lbldob);

        JLabel tdob = new JLabel("Date Of Birth");
        tdob.setBounds(200, 200, 150, 30);
        tdob.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(tdob);


        JLabel lblsalary = new JLabel("Salary");
        lblsalary.setBounds(450, 200, 150, 30);
        lblsalary.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblsalary);

        tsalary = new JTextField();
        tsalary.setBounds(620, 200, 180, 30);
        tsalary.setBackground(new Color(177, 252, 197));
        add(tsalary);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(50, 250, 150, 30);
        lblAddress.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblAddress);

        taddress = new JTextField();
        taddress.setBounds(200, 250, 180, 30);
        taddress.setBackground(new Color(177, 252, 197));
        add(taddress);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(450, 250, 150, 30);
        lblPhone.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblPhone);

        tphone = new JTextField();
        tphone.setBounds(620, 250, 180, 30);
        tphone.setBackground(new Color(177, 252, 197));
        add(tphone);

        JLabel lblEmail = new JLabel("Eamil");
        lblEmail.setBounds(50, 300, 150, 30);
        lblEmail.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblEmail);

        temail = new JTextField();
        temail.setBounds(200, 300, 180, 30);
        temail.setBackground(new Color(177, 252, 197));
        add(temail);

        JLabel lblEducation = new JLabel("Highest Qualification");
        lblEducation.setBounds(450, 300, 150, 30);
        lblEducation.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblEducation);

        teducation = new JTextField();
        teducation.setBounds(620, 300, 180, 30);
        teducation.setBackground(new Color(177, 252, 197));
        add(teducation);


        JLabel lblAadhar = new JLabel("Aadhar Number");
        lblAadhar.setBounds(450, 350, 150, 30);
        lblAadhar.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblAadhar);

        JLabel taadhar = new JLabel();
        taadhar.setBounds(620, 350, 180, 30);
        taadhar.setBackground(new Color(177, 252, 197));
        add(taadhar);

        JLabel lblEmpid = new JLabel("Employee ID");
        lblEmpid.setBounds(50, 400, 150, 30);
        lblEmpid.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblEmpid);

        tempid = new JLabel();
        tempid.setBounds(200, 400, 180, 30);
        tempid.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        tempid.setForeground(Color.RED);
        add(tempid);

        JLabel lblDesignation = new JLabel("Designation:");
        lblDesignation.setBounds(50, 350, 150, 30);
        lblDesignation.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(lblDesignation);

        tdesignation = new JTextField();
        tdesignation.setBounds(200, 350, 180, 30);
        tdesignation.setBackground(new Color(177, 252, 197));
        add(tdesignation);

        try {
            conn c = new conn();
            String query = "select * from employee where empId = '" + number + "'";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()) {
                tname.setText(resultSet.getString("name"));
                tfname.setText(resultSet.getString("fname"));
                tdob.setText(resultSet.getString("dob"));
                taddress.setText(resultSet.getString("address"));
                tsalary.setText(resultSet.getString("salary"));
                tphone.setText(resultSet.getString("phone"));
                temail.setText(resultSet.getString("email"));
                teducation.setText(resultSet.getString("education"));
                taadhar.setText(resultSet.getString("aadhar"));
                tempid.setText(resultSet.getString("empId"));
                tdesignation.setText(resultSet.getString("designation"));
            }
        }catch (Exception e) {
            e.printStackTrace();
        }

        add = new JButton("UPDATE");
        add.setBounds(250, 550, 150, 40);
        add.setBackground(Color.black);
        add.setForeground(Color.white);
        add.addActionListener(this);
        add(add);

        back = new JButton("BACK");
        back.setBounds(450, 550, 150, 40);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        setSize(900, 700);
        setLayout(null);
        setVisible(true);
        ;
        setLocation(300, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add){
            String fname = tfname.getText();
            String salary = tsalary.getText();
            String address = taddress.getText();
            String phone = tphone.getText();
            String email = temail.getText();
            String education = teducation.getText();
            String designation = tdesignation.getText();

            try {
                conn c = new conn();
                String query = "update employee set fname = '"+fname+"', salary = '"+salary+"', address = '"+address+"', phone = '"+phone+"', email = '"+email+"', education = '"+education+"', designation = '"+designation+"' where empId = '"+number+"'";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details updated successfully");
                setVisible(false);
                new Main();
            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
            new ViewEmployee();
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee("");
    }
}
