import javax.swing.*;
import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Crear la ventana
    JFrame ventana = new JFrame("¡Cuenta atrás!");
    ventana.setSize(420,220);
    ventana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    ventana.setLocationRelativeTo(null);
    ventana.setLayout(new BorderLayout());
    ventana.getContentPane().setBackground(Color.decode("#477998"));

    // Crear la etiqueta
    JLabel lblEvento = new JLabel("Jura de Bandera 2026", SwingConstants.CENTER);
    lblEvento.setFont(new Font("Arial", Font.BOLD, 25));
    lblEvento.setForeground(Color.WHITE);
    lblEvento.setBorder(BorderFactory.createEmptyBorder(20,0,10,0));

    // Crear la etiqueta del contador
    JLabel lblContador = new JLabel("Calculando...", SwingConstants.CENTER);
    lblContador.setFont(new Font("Monospaced", Font.BOLD, 36));
    lblContador.setForeground(Color.GRAY);

    // Crear etiqueta de subtítulo
    JLabel lblSub = new JLabel("días  horas  minutos  segundos", SwingConstants.CENTER);
    lblSub.setFont(new Font("Arial", Font.PLAIN, 13));
    lblSub.setForeground(Color.GRAY);
    lblSub.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

    // Añadir a la ventana
    ventana.add(lblEvento,   BorderLayout.NORTH);
    ventana.add(lblContador, BorderLayout.CENTER);
    ventana.add(lblSub,      BorderLayout.SOUTH);
    ventana.setVisible(true);

    // Temporizador: se actualiza cada segundo
    LocalDateTime evento = LocalDateTime.of(2026, 07, 11, 0, 0, 0);

    Timer timer = new Timer(1000, e -> {
        Duration diferencia = Duration.between(LocalDateTime.now(), evento);

        if (diferencia.isNegative()) {
            lblContador.setText("🎉 ¡Ya llegó!");
            lblContador.setForeground(Color.YELLOW);
        } else {
            long d  = diferencia.toDays();
            long h  = diferencia.toHours()   % 24;
            long m  = diferencia.toMinutes()  % 60;
            long s  = diferencia.toSeconds()  % 60;

            lblContador.setText(
                    String.format("%03dd  %02dh  %02dm  %02ds", d, h, m, s)
            );
        }
    });

    timer.start(); // arrancar el temporizador
}



