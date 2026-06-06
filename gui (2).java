import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MizaGUI extends JFrame {

    private ArrayList<Steklenica> seznam = new ArrayList<>();
    private DefaultTableModel model;

    private JTextField txtBarva = new JTextField(10);
    private JTextField txtVolumen = new JTextField(10);

    private JTable tabela;

    public MizaGUI() {
        setTitle("Seznam steklenic");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // tabela
        model = new DefaultTableModel(new String[]{"Barva", "Volumen"}, 0);
        tabela = new JTable(model);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        // panel za vnos
        JPanel panel = new JPanel();
        panel.add(new JLabel("Barva:"));
        panel.add(txtBarva);
        panel.add(new JLabel("Volumen:"));
        panel.add(txtVolumen);

        JButton btnDodaj = new JButton("Dodaj / Posodobi");
        btnDodaj.addActionListener(e -> dodajAliPosodobi());
        panel.add(btnDodaj);

        add(panel, BorderLayout.NORTH);
    }

    private void dodajAliPosodobi() {
        try {
            String barva = txtBarva.getText();
            double volumen = Double.parseDouble(txtVolumen.getText());

            Steklenica s = new Steklenica(barva, volumen);
            seznam.add(s);

            osveziTabelo();

            txtBarva.setText("");
            txtVolumen.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Napaka: " + e.getMessage());
        }
    }

    private void osveziTabelo() {
        model.setRowCount(0);
        for (Steklenica s : seznam) {
            model.addRow(new Object[]{s.getBarva(), s.getVolumen()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MizaGUI().setVisible(true));
    }
}