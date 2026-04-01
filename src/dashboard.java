import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class dashboard extends  JFrame{
    private JButton registerNewBusButton;
    private JButton assignedStudentToBusButton;
    private JPanel dpanel;
    private JButton exitButton;
    public dashboard() {
        setTitle("Dashboard");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(dpanel);
        setLocationRelativeTo(null);
        registerNewBusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new busregistration().setVisible(true);

            }
        });
        assignedStudentToBusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new studentassign().setVisible(true);

            }
        });
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(null,"Are you sure you want to logout?",
                        "Exit ",JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

    }
    static void main() {
        new dashboard().setVisible(true);
    }
}
