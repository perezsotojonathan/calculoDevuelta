import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Frmdevuelta extends JFrame {

    public Frmdevuelta() {
        setSize(400, 400);
        setTitle("Calculo de una devuelta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominación:");
        lblDenominacion.setBounds(10, 10, 100, 25);
        add(lblDenominacion);

        JComboBox cmbDenominacion = new JComboBox();
        cmbDenominacion.setBounds(120, 10, 100, 25);
        add(cmbDenominacion);

        int[] denominaciones = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
        for (int denominacion : denominaciones) {
            cmbDenominacion.addItem(denominacion);
        }

        JButton btnExistencia = new JButton("Actualizar existencia");
        btnExistencia.setBounds(10, 45, 180, 25);
        add(btnExistencia);

        JTextField txtExistencia = new JTextField();
        txtExistencia.setBounds(200, 45, 50, 25);
        add(txtExistencia);

        JLabel lblDevuelta = new JLabel("Valor a Devolver:");
        lblDevuelta.setBounds(10, 80, 100, 25);
        add(lblDevuelta);

        JTextField txtDevuelta = new JTextField();
        txtDevuelta.setBounds(120, 80, 100, 25);
        add(txtDevuelta);

        JButton btnDevuelta = new JButton("Calcular");
        btnDevuelta.setBounds(230, 80, 100, 25);
        add(btnDevuelta);

        JTable tblDevuelta = new JTable();
        JScrollPane spDevuelta = new JScrollPane(tblDevuelta);
        spDevuelta.setBounds(10, 120, 370, 200);
        add(spDevuelta);

        String[] encabezados = { "Cantidad", "Presentación", "Denominación" };

        DefaultTableModel modelo = new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(modelo);

        // Eventos
        btnExistencia.addActionListener(e -> {
            actualizarExistencia();
        });

        btnDevuelta.addActionListener(e -> {
            calcularDevuelta();
        });

    }

    private void actualizarExistencia() {
        JOptionPane.showMessageDialog(null, "Hizo clic en ACTUALIZAR EXISTENCIA");
    }

    private void calcularDevuelta() {
        JOptionPane.showMessageDialog(null, "Hizo clic en CALCULAR DEVUELTA");
    }

    public void setVisible(Object b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVisible'");
    }

}


