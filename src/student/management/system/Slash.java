package student.management.system;

import java.awt.EventQueue;
import java.util.logging.Logger;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;



public class Slash extends JFrame implements Runnable{

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    Thread t;


    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Slash frame = new Slash();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Slash() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(250, 75, 1000, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        
        ImageIcon i1 = new ImageIcon("C:\\Users\\Sakshi\\eclipse-workspace\\Student.management.system\\icons\\third.jpg");

        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1000, 700);  
        contentPane.add(image);
        
        
        
        
        t = new Thread(this);
        t.start();
    }

    public void run() {
        try {
            Thread.sleep(2000);
            setVisible(false);
            new Login().setVisible(true);
            dispose();
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
