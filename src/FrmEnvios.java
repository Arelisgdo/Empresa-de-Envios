import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import costo.Envio;
import costo.EnvioAereo;
import costo.EnvioMaritimo;
import costo.EnvioTerrestre;

public class FrmEnvios extends JFrame {

    private JTable tblEnvios;
    private JPanel pnlEditarEnvio;
    private JTextField txtCodigo, txtRemitente, txtDistancia, txtPeso;
    private JComboBox<String> cmbTipoPaquete;
    private JTabbedPane tp;
    private List<Envio> listaEnvios;

    public FrmEnvios() {
        setSize(800, 500);
        setTitle("Gestión de Envíos");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        listaEnvios = new ArrayList<>();

        JToolBar tbEnvios = new JToolBar();
        tbEnvios.setFloatable(false);

        JButton btnAgregar = new JButton();
        btnAgregar.setIcon(new ImageIcon(getClass().getResource("/iconos/Agregar.png")));
        btnAgregar.setToolTipText("Agregar Envío");
        tbEnvios.add(btnAgregar);

        JButton btnEliminar = new JButton();
        btnEliminar.setIcon(new ImageIcon(getClass().getResource("/iconos/Eliminar.png")));
        btnEliminar.setToolTipText("Eliminar Envío");
        tbEnvios.add(btnEliminar);

        JPanel pnlEnvios = new JPanel();
        pnlEnvios.setLayout(new BoxLayout(pnlEnvios, BoxLayout.Y_AXIS));

        pnlEditarEnvio = new JPanel();
        pnlEditarEnvio.setPreferredSize(new Dimension(800, 120));
        pnlEditarEnvio.setLayout(null);

        JLabel lblCodigo = new JLabel("Número");
        lblCodigo.setBounds(10, 10, 80, 25);
        pnlEditarEnvio.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(90, 10, 180, 25);
        pnlEditarEnvio.add(txtCodigo);

        JLabel lblTipo = new JLabel("Tipo");
        lblTipo.setBounds(300, 10, 80, 25);
        pnlEditarEnvio.add(lblTipo);

        cmbTipoPaquete = new JComboBox<>(new String[]{
            "Seleccionar...", "Terrestre", "Maritimo", "Aéreo"
        });
        cmbTipoPaquete.setBounds(400, 10, 120, 25);
        pnlEditarEnvio.add(cmbTipoPaquete);

        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setBounds(10, 45, 80, 25);
        pnlEditarEnvio.add(lblCliente);

        txtRemitente = new JTextField();
        txtRemitente.setBounds(90, 45, 180, 25);
        pnlEditarEnvio.add(txtRemitente);

        JLabel lblDistancia = new JLabel("Distancia (Km)");
        lblDistancia.setBounds(300, 45, 100, 25);
        pnlEditarEnvio.add(lblDistancia);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(400, 45, 120, 25);
        pnlEditarEnvio.add(txtDistancia);

        JLabel lblPeso = new JLabel("Peso (Kg)");
        lblPeso.setBounds(10, 80, 80, 25);
        pnlEditarEnvio.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(90, 80, 180, 25);
        pnlEditarEnvio.add(txtPeso);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(300, 80, 100, 30);
        pnlEditarEnvio.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(420, 80, 100, 30);
        pnlEditarEnvio.add(btnCancelar);

        String[] columnas = {"Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        tblEnvios = new JTable(modelo);
        JScrollPane spListaEnvios = new JScrollPane(tblEnvios);

        pnlEnvios.add(pnlEditarEnvio);
        pnlEnvios.add(spListaEnvios);

        JScrollPane spEnvios = new JScrollPane(pnlEnvios);
        spEnvios.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        tp = new JTabbedPane();
        tp.addTab("Envíos", spEnvios);

        getContentPane().add(tbEnvios, BorderLayout.NORTH);
        getContentPane().add(tp, BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> {
            try {
                String codigo = txtCodigo.getText();
                String cliente = txtRemitente.getText();
                double peso = Double.parseDouble(txtPeso.getText());
                double distancia = Double.parseDouble(txtDistancia.getText());
                String tipo = (String) cmbTipoPaquete.getSelectedItem();

                Envio envio = null;

                switch (tipo) {
                    case "Terrestre":
                        envio = new EnvioTerrestre(codigo, cliente, peso, distancia);
                        break;
                    case "Aéreo":
                        envio = new EnvioAereo(codigo, cliente, peso, distancia);
                        break;
                    case "Maritimo":
                        envio = new EnvioMaritimo(codigo, cliente, peso, distancia);
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, "Seleccione un tipo de envío válido.");
                        return;
                }

                double costo = envio.calcularCosto();
                listaEnvios.add(envio);

                DefaultTableModel model = (DefaultTableModel) tblEnvios.getModel();
                model.addRow(new Object[]{
                    tipo, codigo, cliente, peso, distancia, "$ " + costo
                });

                JOptionPane.showMessageDialog(this,
                        "Envío agregado con éxito.\nCosto: $ " + costo);

                txtCodigo.setText("");
                txtRemitente.setText("");
                txtDistancia.setText("");
                txtPeso.setText("");
                cmbTipoPaquete.setSelectedIndex(0);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos para peso y distancia.");
            }
        });

        btnEliminar.addActionListener(e -> {
            int filaSeleccionada = tblEnvios.getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un envío para eliminar.");
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro de eliminar este envío?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                DefaultTableModel model = (DefaultTableModel) tblEnvios.getModel();
                listaEnvios.remove(filaSeleccionada); 
                model.removeRow(filaSeleccionada);    
                JOptionPane.showMessageDialog(this, "Envío eliminado correctamente.");
            }
        });
    }
}
