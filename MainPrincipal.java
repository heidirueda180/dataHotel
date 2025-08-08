import javax.swing.*;
import java.awt.*;

public class MainPrincipal {
    public static void main(String[] args) {
        // Modelos
        HuespedModel huespedModel = new HuespedModel();
        HabitacionModel habitacionModel = new HabitacionModel();
        ReservaModel reservaModel = new ReservaModel();

        // Vistas
        HuespedView huespedView = new HuespedView();
        HabitacionView habitacionView = new HabitacionView();
        ReservaView reservaView = new ReservaView();

        // Controladores
        new HuespedController(huespedModel, huespedView);
        new HabitacionController(habitacionModel, habitacionView);
        new ReservaController(reservaModel, reservaView, habitacionModel, huespedModel);

        // Crear la ventana principal con pestañas
        JFrame mainFrame = new JFrame("Sistema de Gestión Hotelera");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(900, 600);
        mainFrame.setLocationRelativeTo(null);

        // Pestañas
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Huéspedes", huespedView.getContentPane());
        tabbedPane.addTab("Habitaciones", habitacionView.getContentPane());
        tabbedPane.addTab("Reservas", reservaView.getContentPane());

        mainFrame.setContentPane(tabbedPane);
        mainFrame.setVisible(true);
    }
}

