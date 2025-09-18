////package student.management.system;
////
////import java.awt.EventQueue;
////import javax.swing.JFrame;
////import javax.swing.JPanel;
////import javax.swing.border.EmptyBorder;
////import java.awt.Color;
////import javax.swing.JLabel;
////import java.awt.Font;
////import javax.swing.ImageIcon;
////import javax.swing.JTextField;
////import javax.swing.JPasswordField;
////import javax.swing.JButton;
////import java.awt.Image;
////import java.awt.event.ActionListener;
////import java.awt.event.ActionEvent;
////import java.sql.*;
////import javax.swing.JOptionPane;
////import javax.swing.JPopupMenu;
////
////
////
////public class Login extends JFrame implements ActionListener {
////
////    private static final long serialVersionUID = 1L;
////    private JPanel contentPane;
////    private JTextField textField;
////    private JPasswordField passwordField;
////    private JButton btnNewButton, btnNewButton_1;
////
////    /**
////     * Launch the application.
////     */
////    public static void main(String[] args) {
////        EventQueue.invokeLater(new Runnable() {
////            public void run() {
////                try {
////                    Login frame = new Login();
////                    frame.setVisible(true);
////                } catch (Exception e) {
////                    e.printStackTrace();
////                }
////            }
////        });
////    }
//
//    /**
//     * Create the frame.
//     */
//    public Login() {
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setBounds(400, 150, 700, 500);
//        contentPane = new JPanel();
//        contentPane.setBackground(Color.WHITE);
//        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
//
//        setContentPane(contentPane);
//        contentPane.setLayout(null);
//              
//        JLabel lblNewLabel = new JLabel("Username :");
//        lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
//        lblNewLabel.setBounds(69, 89, 109, 23);
//        contentPane.add(lblNewLabel);
//
//        textField = new JTextField();
//        textField.setFont(new Font("Times New Roman", Font.PLAIN, 20));
//        textField.setBounds(212, 89, 179, 28);
//        contentPane.add(textField);
//        textField.setColumns(10);
//
//        JLabel lblNewLabel_1 = new JLabel("Password :");
//        lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
//        lblNewLabel_1.setBounds(68, 146, 99, 23);
//        contentPane.add(lblNewLabel_1);
//
//        passwordField = new JPasswordField();
//        passwordField.setFont(new Font("Times New Roman", Font.PLAIN, 20));
//        passwordField.setBounds(212, 146, 179, 28);
//        contentPane.add(passwordField);
//
//        btnNewButton = new JButton("Login");
//        btnNewButton.setForeground(Color.WHITE);
//        btnNewButton.setBackground(Color.BLACK);
//        btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
//        btnNewButton.setBounds(82, 239, 99, 28);
//        btnNewButton.addActionListener(this);
//        contentPane.add(btnNewButton);
//
//        btnNewButton_1 = new JButton("Cancel");
//        btnNewButton_1.setForeground(Color.WHITE);
//        btnNewButton_1.setBackground(Color.BLACK);
//        btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
//        btnNewButton_1.setBounds(250, 239, 99, 28);
//        btnNewButton_1.addActionListener(this);
//        contentPane.add(btnNewButton_1);
//
//        ImageIcon i1 = new ImageIcon("C:\\Users\\Sakshi\\eclipse-workspace\\Student.management.system\\icons\\second.jpg");
//        Image scaledImage = i1.getImage().getScaledInstance(300, 450, Image.SCALE_DEFAULT);
//        ImageIcon i2 = new ImageIcon(scaledImage);
//
//        JLabel image = new JLabel(i2);
//        image.setBounds(350, 50, 300, 450);  
//        contentPane.add(image);
//        
//        JPopupMenu popupMenu_1 = new JPopupMenu();
//        popupMenu_1.setBounds(206, 22, 200, 50);
//        contentPane.add(popupMenu_1);
//    }
//
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource() == btnNewButton) {
//            
//            String username = textField.getText();
//            String password = new String(passwordField.getPassword());
//  
//            
//            String query= "SELECT  * FROM Login WHERE username='"+username+"'AND password='"+password+"'";
//           try {
//        	   Connect conn = new Connect();
//        	   
//        	   ResultSet rs = conn.executeQuery(query);
//        	   
//        	   if(rs.next()) {
//        		   JOptionPane.showMessageDialog(null, "Login Successful");
//        		   setVisible(false);
//        		   new Project().setVisible(true);
//        	   } else {
//        		   JOptionPane.showMessageDialog(null,"Invalid username or password");
//        		   setVisible(false);
//        	   }
//           }catch(Exception ex) {
//        	   ex.printStackTrace();
//           }
//        }
//        else if (e.getSource() == btnNewButton_1) {
//        	
//             setVisible(false);
//             dispose();
//        }
//    }
//}
