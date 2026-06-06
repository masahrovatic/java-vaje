import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MizaTableModel extends DefaultTableModel implements ActionListener {

    private ArrayList<Miza> seznam;

    public MizaTableModel() {
        super(new String[]{"Material", "Noge", "Zasedena"}, 0);
        seznam = new ArrayList<>();
    }

    public void dodajMizo(Miza m) {
        seznam.add(m);
        addRow(new Object[]{m.getMaterial(), m.getNoge(), m.isZasedena()});
    }

    public ArrayList<Miza> getSeznam() {
        return seznam;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // če bi želeli obdelati akcije iz GUI (opcijsko)
        System.out.println("Akcija: " + e.getActionCommand());
    }
}