import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class busregistration extends JFrame{
    private JTextField route;
    private JTextField stop;
    private JButton saveButton;
    private JPanel bpanel;
    private JButton back;

    public busregistration() {
        setTitle("Bus Route Form");
        setSize(300,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(bpanel);
        setLocationRelativeTo(null);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String rota = route.getText();
                String stop1 = stop.getText();
                if (rota.isEmpty() || stop1.isEmpty()) {
                    JOptionPane.showMessageDialog(null,"Please fill in all fields");
                } else {
                    JOptionPane.showMessageDialog(null, "Saved Route: " + rota + "\n" + "Stop: " + stop1);
                }
            }
        });
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new dashboard();
                dispose();
            }
        });

    }

    static void main() {
        new busregistration();
    }
}
