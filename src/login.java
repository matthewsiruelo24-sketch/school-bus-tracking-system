import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class login extends JFrame{
    private JButton loginButton;
    private JTextField password;
    private JTextField user;
    private JPanel lpanel;
    public login() {
        setTitle("School Bus Tracking System Login");
        setSize(350,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(lpanel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user1 = user.getText();
                String pass = password.getText();
                if (user1.equals("user") && pass.equals("user123")) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    new dashboard().setVisible(true);
                    dispose();

                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password.");
                }

            }
        });
    }

    static void main() {
        new login().setVisible(true);
    }
}
