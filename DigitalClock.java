import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DigitalClock extends JFrame {

    private JLabel timeLabel;
    private JLabel dateLabel;

    public DigitalClock() {

        // Configurações da Janela
        setTitle("Relógio Digital");
        setSize(400, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Configurações do Painel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30));

        // Label da Hora
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Arial", Font.BOLD, 60));
        timeLabel.setForeground(Color.WHITE);
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Label da Data
        dateLabel = new JLabel();
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        dateLabel.setForeground(Color.WHITE);
        dateLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Adicionando os Componentes
        panel.add(timeLabel, BorderLayout.CENTER);
        panel.add(dateLabel, BorderLayout.SOUTH);

        add(panel);

        // Atualizar o Relógio a cada Segundo
        Timer timer = new Timer(1000, e -> updateClock());
        timer.start();

        // Atualizar Imediatamente ao Iniciar
        updateClock();
        
        // Exibir a Janela
        setVisible(true);

    }

    private void updateClock() {

        // Obter a Hora Atual
        LocalTime time = LocalTime.now();

        // Formatar a Hora
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Atualizar os Labels
        timeLabel.setText(time.format(timeFormatter));
        dateLabel.setText(java.time.LocalDate.now().format(dateFormatter));
        
    }

    public static void main(String[] args) {

        // Inicar a Aplicação na Event Dispatch Tread
        SwingUtilities.invokeLater(() -> {
            new DigitalClock();
        });
    }


}
