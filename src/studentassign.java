import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class studentassign extends JFrame {
    private JTextField student;
    private JTextField busroute;
    private JButton assignButton;
    private JPanel spanel;
    private JButton back1;

    public studentassign() {
        setTitle("Assign Student to Bus");
        setSize(300,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(spanel);
        setLocationRelativeTo(null);

        assignButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String stud = student.getText();
                String bus = busroute.getText();
                JOptionPane.showMessageDialog(null, stud + " assigned to " + bus);

            }
        });
        back1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new dashboard();
                dispose();
            }
        });
    }

    static void main() {
        new studentassign();
    }
}
