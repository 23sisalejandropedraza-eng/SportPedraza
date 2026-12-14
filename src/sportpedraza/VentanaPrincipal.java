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

    private JPanel panelGraficas;

    private JComboBox<String> comboActividadOcupacion;
    private JPanel panelBarraOcupacion;
    private int alturaBarraActual = 0;
    private Timer timerOcupacion;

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

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", crearPanelSocios());
        pestanas.addTab("Actividades y reservas", crearPanelReservas());
        pestanas.addTab("Graficas", panelGraficas);
        pestanas.addTab("Ocupacion", crearPanelOcupacion());

        add(pestanas, BorderLayout.CENTER);
        iniciarAnimacionOcupacion();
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

    private int contarReservasActividad(String actividad) {
        int total = 0;

        for (int i = 0; i < reservasSocio.length; i++) {
            if (!reservaInicialCancelada[i] && reservasActividad[i].equals(actividad)) {
                total++;
            }
        }

        for (int i = 0; i < totalReservasNuevas; i++) {
            if (!reservaCancelada[i] && reservasNuevasActividad[i].equals(actividad)) {
                total++;
            }
        }

        return total;
    }

    private int obtenerMaxPlazasActividad(String actividad) {
        for (int i = 0; i < actividadesNombre.length; i++) {
            if (actividadesNombre[i].equals(actividad)) {
                return actividadesPlazas[i];
            }
        }
        return 0;
    }

    private int calcularPorcentajeActividad(String actividad) {
        int maxPlazas = obtenerMaxPlazasActividad(actividad);
        int ocupadas = contarReservasActividad(actividad);
        if (maxPlazas > 0) {
            return (ocupadas * 100) / maxPlazas;
        }
        return 0;
    }

    private Color obtenerColorPorcentaje(int porcentaje) {
        if (porcentaje >= 80) {
            return Color.RED;
        } else if (porcentaje >= 50) {
            return Color.ORANGE;
        } else {
            return Color.GREEN;
        }
    }

    private void reservarPlaza() {
        if (comboSocio.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(VentanaPrincipal.this, "No hay socios disponibles");
            return;
        }

        String socio = comboSocio.getSelectedItem().toString();
        String actividad = comboActividad.getSelectedItem().toString();
        int maxPlazas = obtenerMaxPlazasActividad(actividad);
        int ocupadas = contarReservasActividad(actividad);
        boolean yaReservada = false;

        for (int i = 0; i < reservasSocio.length; i++) {
            if (!reservaInicialCancelada[i] && reservasSocio[i].equals(socio) && reservasActividad[i].equals(actividad)) {
                yaReservada = true;
            }
        }

        for (int i = 0; i < totalReservasNuevas; i++) {
            if (!reservaCancelada[i] && reservasNuevasSocio[i].equals(socio) && reservasNuevasActividad[i].equals(actividad)) {
                yaReservada = true;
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
            panelGraficas.repaint();
            iniciarAnimacionOcupacion();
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
            panelGraficas.repaint();
            iniciarAnimacionOcupacion();
        }
    }

    private JPanel crearPanelGraficas() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.BOLD, 18));
                g2.drawString("Reservas por actividad", 120, 35);

                int inicioX = 140;
                int inicioY = 75;
                int separacionY = 65;
                int altoBarra = 30;
                int escalaAncho = 35;

                for (int i = 0; i < actividadesNombre.length; i++) {
                    String actividad = actividadesNombre[i];
                    int totalReservas = contarReservasActividad(actividad);
                    int y = inicioY + i * separacionY;
                    int anchoBarra = totalReservas * escalaAncho;

                    g2.setColor(Color.BLACK);
                    g2.setFont(new Font("Arial", Font.PLAIN, 14));
                    g2.drawString(actividad, 35, y + 20);

                    g2.setColor(new Color(70, 130, 220));
                    g2.fillRect(inicioX, y, anchoBarra, altoBarra);

                    g2.setColor(Color.BLACK);
                    g2.drawString("" + totalReservas, inicioX + anchoBarra + 10, y + 20);
                }
            }
        };

        panel.setBackground(Color.WHITE);
        return panel;
    }

    private void iniciarAnimacionOcupacion() {
        alturaBarraActual = 0;

        if (timerOcupacion != null && timerOcupacion.isRunning()) {
            timerOcupacion.stop();
        }

        timerOcupacion = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String actividadSeleccionada = comboActividadOcupacion.getSelectedItem().toString();
                int porcentaje = calcularPorcentajeActividad(actividadSeleccionada);
                int alturaObjetivo = porcentaje * 2;

                if (alturaBarraActual < alturaObjetivo) {
                    alturaBarraActual += 4;
                    if (alturaBarraActual > alturaObjetivo) {
                        alturaBarraActual = alturaObjetivo;
                    }
                    panelBarraOcupacion.repaint();
                } else {
                    panelBarraOcupacion.repaint();
                    timerOcupacion.stop();
                }
            }
        });
        timerOcupacion.start();
    }

    private JPanel crearPanelOcupacion() {
        JPanel panelOcupacion = new JPanel();
        panelOcupacion.setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new FlowLayout());

        JLabel lblActividad = new JLabel("Actividad:");
        comboActividadOcupacion = new JComboBox<String>(actividadesNombre);
        comboActividadOcupacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarAnimacionOcupacion();
            }
        });

        panelSuperior.add(lblActividad);
        panelSuperior.add(comboActividadOcupacion);

        panelBarraOcupacion = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                String actividad = comboActividadOcupacion.getSelectedItem().toString();
                int ocupadas = contarReservasActividad(actividad);
                int totales = obtenerMaxPlazasActividad(actividad);
                int porcentaje = calcularPorcentajeActividad(actividad);

                int xBarra = 280;
                int yBase = 290;
                int anchoBarra = 90;
                int alturaMaxima = 200;

                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.BOLD, 16));
                g2.drawString(actividad + " - " + ocupadas + "/" + totales + " (" + porcentaje + "%)", 180, 45);

                g2.drawRect(xBarra, yBase - alturaMaxima, anchoBarra, alturaMaxima);

                g2.setColor(obtenerColorPorcentaje(porcentaje));
                g2.fillRect(xBarra, yBase - alturaBarraActual, anchoBarra, alturaBarraActual);
            }
        };
        panelBarraOcupacion.setBackground(Color.WHITE);

        panelOcupacion.add(panelSuperior, BorderLayout.NORTH);
        panelOcupacion.add(panelBarraOcupacion, BorderLayout.CENTER);

        return panelOcupacion;
    }

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}