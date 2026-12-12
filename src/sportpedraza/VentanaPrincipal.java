package sportpedraza;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {

    private static final String NOMBRE_GIMNASIO = "SportPedraza";

    private String[] sociosDni = {
        "62859103F",
        "51968374T",
        "41836905P",
        "63910472A"
    };
    private String[] sociosNombre = {
        "Antonio Pedraza",
        "Celia Portero",
        "Andres Iniesta",
        "Lamine Yamal"
    };
    private String[] sociosTarifa = {
        "Anual",
        "Trimestral",
        "Mensual",
        "Anual"
    };

    private String[] actividadesNombre = {
        "Spinning",
        "Yoga",
        "Pilates",
        "Boxeo"
    };
    private int[] actividadesPlazas = {
        15,
        20,
        12,
        10
    };

    private String[] reservasSocio = {
        "Andres Iniesta",
        "Celia Portero",
        "Antonio Pedraza",
        "Lamine Yamal"
    };
    private String[] reservasActividad = {
        "Spinning",
        "Yoga",
        "Boxeo",
        "Boxeo"
    };

    private DefaultTableModel modeloSocios;
    private JTable tablaSocios;
    private JTextField txtDni;
    private JTextField txtNombre;
    private JComboBox<String> comboTarifa;
    private JButton btnAnadir;
    private JButton btnEliminar;

    public VentanaPrincipal() {
        setTitle(NOMBRE_GIMNASIO);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(VentanaPrincipal.this, "Cerrando aplicacion");
                System.exit(0);
            }
        });
        menuArchivo.add(itemSalir);
        menuBar.add(menuArchivo);
        setJMenuBar(menuBar);

        JPanel panelSocios = new JPanel();
        panelSocios.setLayout(new BorderLayout());

        JPanel panelArriba = new JPanel();
        panelArriba.setLayout(new FlowLayout());

        JLabel lblDni = new JLabel("DNI:");
        txtDni = new JTextField(10);
        JLabel lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField(20);
        JLabel lblTarifa = new JLabel("Tarifa:");

        String[] tarifas = {"Mensual", "Trimestral", "Anual"};
        comboTarifa = new JComboBox<String>(tarifas);

        btnAnadir = new JButton("Anadir");
        btnAnadir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dni = txtDni.getText();
                String nombre = txtNombre.getText();
                String tarifa = comboTarifa.getSelectedItem().toString();

                if (dni.equals("") || nombre.equals("")) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Faltan datos");
                } else {
                    boolean repetido = false;
                    for (int i = 0; i < modeloSocios.getRowCount(); i++) {
                        if (modeloSocios.getValueAt(i, 0).toString().equalsIgnoreCase(dni)) {
                            repetido = true;
                        }
                    }

                    if (repetido) {
                        JOptionPane.showMessageDialog(VentanaPrincipal.this, "Ese DNI ya existe");
                    } else {
                        String[] fila = {dni, nombre, tarifa};
                        modeloSocios.addRow(fila);
                        txtDni.setText("");
                        txtNombre.setText("");
                    }
                }
            }
        });

        panelArriba.add(lblDni);
        panelArriba.add(txtDni);
        panelArriba.add(lblNombre);
        panelArriba.add(txtNombre);
        panelArriba.add(lblTarifa);
        panelArriba.add(comboTarifa);
        panelArriba.add(btnAnadir);

        String[] columnas = {"DNI", "Nombre", "Tarifa"};
        modeloSocios = new DefaultTableModel(columnas, 0);
        for (int i = 0; i < sociosDni.length; i++) {
            String[] fila = {sociosDni[i], sociosNombre[i], sociosTarifa[i]};
            modeloSocios.addRow(fila);
        }

        tablaSocios = new JTable(modeloSocios);
        JScrollPane scroll = new JScrollPane(tablaSocios);

        JPanel panelAbajo = new JPanel();
        panelAbajo.setLayout(new FlowLayout());
        btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int fila = tablaSocios.getSelectedRow();
                if (fila == -1) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Selecciona una fila");
                } else {
                    modeloSocios.removeRow(fila);
                }
            }
        });
        panelAbajo.add(btnEliminar);

        panelSocios.add(panelArriba, BorderLayout.NORTH);
        panelSocios.add(scroll, BorderLayout.CENTER);
        panelSocios.add(panelAbajo, BorderLayout.SOUTH);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", panelSocios);
        pestanas.addTab("Actividades y reservas", new JPanel());
        pestanas.addTab("Graficas", new JPanel());
        pestanas.addTab("Ocupacion", new JPanel());

        add(pestanas, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}