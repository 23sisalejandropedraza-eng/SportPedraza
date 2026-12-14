package sportpedraza;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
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
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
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
    private boolean[] reservaInicialCancelada = new boolean[reservasSocio.length];

    private String[] dniNuevos = new String[50];
    private int totalDniNuevos = 0;

    private String[] reservasNuevasSocio = new String[100];
    private String[] reservasNuevasActividad = new String[100];
    private boolean[] reservaCancelada = new boolean[100];
    private int totalReservasNuevas = 0;

    private DefaultTableModel modeloSocios;
    private JTable tablaSocios;
    private JTextField txtDni;
    private JTextField txtNombre;
    private JComboBox<String> comboTarifa;

    private DefaultTableModel modeloReservas;
    private JTable tablaReservas;
    private JComboBox<String> comboSocio;
    private JComboBox<String> comboActividad;

    private DefaultTableModel modeloOcupacion;
    private JTable tablaOcupacion;

    private JPanel panelGraficas;
    private int[] alturasActuales = new int[3];
    private Timer timerGrafica;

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

        panelGraficas = crearPanelGraficas();

        final JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", crearPanelSocios());
        pestanas.addTab("Actividades y reservas", crearPanelReservas());
        pestanas.addTab("Graficas", panelGraficas);
        pestanas.addTab("Ocupacion", crearPanelOcupacion());

        pestanas.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                if (pestanas.getSelectedComponent() == panelGraficas) {
                    iniciarAnimacionGrafica();
                }
            }
        });

        add(pestanas, BorderLayout.CENTER);
        iniciarAnimacionGrafica();
    }

    private JPanel crearPanelSocios() {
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

        JButton btnAnadir = new JButton("Anadir");
        btnAnadir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                anadirSocio();
            }
        });

        panelArriba.add(lblDni);
        panelArriba.add(txtDni);
        panelArriba.add(lblNombre);
        panelArriba.add(txtNombre);
        panelArriba.add(lblTarifa);
        panelArriba.add(comboTarifa);
        panelArriba.add(btnAnadir);

        String[] columnasSocios = {"DNI", "Nombre", "Tarifa"};
        modeloSocios = new DefaultTableModel(columnasSocios, 0);
        for (int i = 0; i < sociosDni.length; i++) {
            String[] fila = {sociosDni[i], sociosNombre[i], sociosTarifa[i]};
            modeloSocios.addRow(fila);
        }

        tablaSocios = new JTable(modeloSocios);
        JScrollPane scrollSocios = new JScrollPane(tablaSocios);

        JPanel panelAbajo = new JPanel();
        panelAbajo.setLayout(new FlowLayout());

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarSocio();
            }
        });
        panelAbajo.add(btnEliminar);

        panelSocios.add(panelArriba, BorderLayout.NORTH);
        panelSocios.add(scrollSocios, BorderLayout.CENTER);
        panelSocios.add(panelAbajo, BorderLayout.SOUTH);

        return panelSocios;
    }

    private void anadirSocio() {
        String dni = txtDni.getText().trim();
        String nombre = txtNombre.getText().trim();
        String tarifa = comboTarifa.getSelectedItem().toString();

        if (dni.equals("") || nombre.equals("")) {
            JOptionPane.showMessageDialog(VentanaPrincipal.this, "Faltan datos");
        } else {
            boolean repetido = false;
            for (int i = 0; i < sociosDni.length; i++) {
                if (sociosDni[i].equalsIgnoreCase(dni)) {
                    repetido = true;
                }
            }
            for (int i = 0; i < totalDniNuevos; i++) {
                if (dniNuevos[i].equalsIgnoreCase(dni)) {
                    repetido = true;
                }
            }

            if (repetido) {
                JOptionPane.showMessageDialog(VentanaPrincipal.this, "Ese DNI ya existe");
            } else {
                String[] fila = {dni, nombre, tarifa};
                modeloSocios.addRow(fila);
                dniNuevos[totalDniNuevos] = dni;
                totalDniNuevos++;
                comboSocio.addItem(nombre);
                txtDni.setText("");
                txtNombre.setText("");
                iniciarAnimacionGrafica();
            }
        }
    }

    private void eliminarSocio() {
        int fila = tablaSocios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(VentanaPrincipal.this, "Selecciona una fila");
        } else {
            String nombreEliminado = modeloSocios.getValueAt(fila, 1).toString();
            modeloSocios.removeRow(fila);
            tablaSocios.clearSelection();
            comboSocio.removeItem(nombreEliminado);
            iniciarAnimacionGrafica();
        }
    }

    private JPanel crearPanelReservas() {
        JPanel panelReservas = new JPanel();
        panelReservas.setLayout(new BorderLayout());

        JPanel panelReservasArriba = new JPanel();
        panelReservasArriba.setLayout(new FlowLayout());

        JLabel lblSocio = new JLabel("Socio:");
        comboSocio = new JComboBox<String>(sociosNombre);

        JLabel lblActividad = new JLabel("Actividad:");
        comboActividad = new JComboBox<String>(actividadesNombre);

        JButton btnReservar = new JButton("Reservar");
        btnReservar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reservarPlaza();
            }
        });

        panelReservasArriba.add(lblSocio);
        panelReservasArriba.add(comboSocio);
        panelReservasArriba.add(lblActividad);
        panelReservasArriba.add(comboActividad);
        panelReservasArriba.add(btnReservar);

        String[] columnasReservas = {"Socio", "Actividad"};
        modeloReservas = new DefaultTableModel(columnasReservas, 0);
        for (int i = 0; i < reservasSocio.length; i++) {
            String[] fila = {reservasSocio[i], reservasActividad[i]};
            modeloReservas.addRow(fila);
        }

        tablaReservas = new JTable(modeloReservas);
        JScrollPane scrollReservas = new JScrollPane(tablaReservas);

        JPanel panelReservasAbajo = new JPanel();
        panelReservasAbajo.setLayout(new FlowLayout());

        JButton btnCancelarReserva = new JButton("Cancelar reserva");
        btnCancelarReserva.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelarReserva();
            }
        });
        panelReservasAbajo.add(btnCancelarReserva);

        panelReservas.add(panelReservasArriba, BorderLayout.NORTH);
        panelReservas.add(scrollReservas, BorderLayout.CENTER);
        panelReservas.add(panelReservasAbajo, BorderLayout.SOUTH);

        return panelReservas;
    }

    private void reservarPlaza() {
        if (comboSocio.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(VentanaPrincipal.this, "No hay socios disponibles");
            return;
        }

        String socio = comboSocio.getSelectedItem().toString();
        String actividad = comboActividad.getSelectedItem().toString();

        int maxPlazas = 0;
        for (int i = 0; i < actividadesNombre.length; i++) {
            if (actividadesNombre[i].equals(actividad)) {
                maxPlazas = actividadesPlazas[i];
            }
        }

        int ocupadas = 0;
        boolean yaReservada = false;

        for (int i = 0; i < reservasSocio.length; i++) {
            if (!reservaInicialCancelada[i]) {
                if (reservasActividad[i].equals(actividad)) {
                    ocupadas++;
                }
                if (reservasSocio[i].equals(socio) && reservasActividad[i].equals(actividad)) {
                    yaReservada = true;
                }
            }
        }

        for (int i = 0; i < totalReservasNuevas; i++) {
            if (!reservaCancelada[i]) {
                if (reservasNuevasActividad[i].equals(actividad)) {
                    ocupadas++;
                }
                if (reservasNuevasSocio[i].equals(socio) && reservasNuevasActividad[i].equals(actividad)) {
                    yaReservada = true;
                }
            }
        }

        if (yaReservada) {
            JOptionPane.showMessageDialog(VentanaPrincipal.this, "Ese socio ya tiene reserva en esa actividad");
        } else if (ocupadas >= maxPlazas) {
            JOptionPane.showMessageDialog(VentanaPrincipal.this, "No quedan plazas disponibles");
        } else {
            String[] fila = {socio, actividad};
            modeloReservas.addRow(fila);
            reservasNuevasSocio[totalReservasNuevas] = socio;
            reservasNuevasActividad[totalReservasNuevas] = actividad;
            reservaCancelada[totalReservasNuevas] = false;
            totalReservasNuevas++;
            actualizarOcupacion();
        }
    }

    private void cancelarReserva() {
        int fila = tablaReservas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(VentanaPrincipal.this, "Selecciona una reserva");
        } else {
            String socio = modeloReservas.getValueAt(fila, 0).toString();
            String actividad = modeloReservas.getValueAt(fila, 1).toString();

            for (int i = 0; i < reservasSocio.length; i++) {
                if (!reservaInicialCancelada[i] && reservasSocio[i].equals(socio) && reservasActividad[i].equals(actividad)) {
                    reservaInicialCancelada[i] = true;
                    break;
                }
            }

            for (int i = 0; i < totalReservasNuevas; i++) {
                if (!reservaCancelada[i] && reservasNuevasSocio[i].equals(socio) && reservasNuevasActividad[i].equals(actividad)) {
                    reservaCancelada[i] = true;
                    break;
                }
            }

            modeloReservas.removeRow(fila);
            tablaReservas.clearSelection();
            actualizarOcupacion();
        }
    }

    private int[] obtenerCantidadesTarifas() {
        int mensual = 0;
        int trimestral = 0;
        int anual = 0;

        if (modeloSocios != null) {
            for (int i = 0; i < modeloSocios.getRowCount(); i++) {
                String tarifa = modeloSocios.getValueAt(i, 2).toString();
                if (tarifa.equals("Mensual")) {
                    mensual++;
                } else if (tarifa.equals("Trimestral")) {
                    trimestral++;
                } else if (tarifa.equals("Anual")) {
                    anual++;
                }
            }
        }

        return new int[]{mensual, trimestral, anual};
    }

    private void iniciarAnimacionGrafica() {
        for (int i = 0; i < alturasActuales.length; i++) {
            alturasActuales[i] = 0;
        }

        if (timerGrafica != null && timerGrafica.isRunning()) {
            timerGrafica.stop();
        }

        final int escala = 25;
        timerGrafica = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] cantidades = obtenerCantidadesTarifas();
                boolean terminada = true;

                for (int i = 0; i < cantidades.length; i++) {
                    int objetivo = cantidades[i] * escala;
                    if (alturasActuales[i] < objetivo) {
                        alturasActuales[i] += 3;
                        if (alturasActuales[i] > objetivo) {
                            alturasActuales[i] = objetivo;
                        }
                        terminada = false;
                    }
                }

                panelGraficas.repaint();

                if (terminada) {
                    timerGrafica.stop();
                }
            }
        });
        timerGrafica.start();
    }

    private JPanel crearPanelGraficas() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                String[] tarifas = {"Mensual", "Trimestral", "Anual"};
                int[] cantidades = obtenerCantidadesTarifas();

                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.BOLD, 18));
                g2.drawString("Socios por tarifa", 140, 30);

                int baseY = 280;
                int anchoBarra = 70;
                int separacion = 110;

                g2.drawLine(40, baseY, 400, baseY);

                for (int i = 0; i < cantidades.length; i++) {
                    int x = 55 + i * separacion;
                    int altura = alturasActuales[i];
                    int y = baseY - altura;

                    g2.setColor(Color.ORANGE);
                    g2.fillRect(x, y, anchoBarra, altura);

                    g2.setColor(Color.BLACK);
                    g2.drawString("" + cantidades[i], x + 28, y - 10);
                    g2.drawString(tarifas[i], x + 5, baseY + 25);
                }
            }
        };

        panel.setBackground(Color.WHITE);
        return panel;
    }

    private JPanel crearPanelOcupacion() {
        JPanel panelOcupacion = new JPanel();
        panelOcupacion.setLayout(new BorderLayout());

        String[] columnasOcupacion = {"Actividad", "Plazas totales", "Ocupadas", "Libres"};
        modeloOcupacion = new DefaultTableModel(columnasOcupacion, 0);
        tablaOcupacion = new JTable(modeloOcupacion);
        JScrollPane scrollOcupacion = new JScrollPane(tablaOcupacion);

        actualizarOcupacion();

        panelOcupacion.add(scrollOcupacion, BorderLayout.CENTER);
        return panelOcupacion;
    }

    private void actualizarOcupacion() {
        modeloOcupacion.setRowCount(0);

        for (int i = 0; i < actividadesNombre.length; i++) {
            String actividad = actividadesNombre[i];
            int totales = actividadesPlazas[i];
            int ocupadas = 0;

            for (int j = 0; j < reservasSocio.length; j++) {
                if (!reservaInicialCancelada[j] && reservasActividad[j].equals(actividad)) {
                    ocupadas++;
                }
            }

            for (int j = 0; j < totalReservasNuevas; j++) {
                if (!reservaCancelada[j] && reservasNuevasActividad[j].equals(actividad)) {
                    ocupadas++;
                }
            }

            int libres = totales - ocupadas;
            Object[] fila = {actividad, totales, ocupadas, libres};
            modeloOcupacion.addRow(fila);
        }
    }

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}