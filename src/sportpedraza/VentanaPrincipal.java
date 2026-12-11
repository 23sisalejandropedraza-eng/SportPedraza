package sportpedraza;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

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

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", new JPanel());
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