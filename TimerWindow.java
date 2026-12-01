
import javax.swing.*;
import java.awt.*;

public class TimerWindow extends JFrame {

    private final JTextArea output;
    private final JTextField timeField;
    private final TimerManager timerManager;

    public TimerWindow() {

        setTitle("Planificarea activitatilor - Timer Java");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Titlul aplicatiei
        JLabel title = new JLabel(
                "GESTIONAREA TIMERELOR",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        // Zona cu butoane
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(4, 1, 10, 10));

        JButton delayButton = new JButton("Porneste Timer 1 - 5 secunde");
        JButton periodicButton = new JButton("Porneste Timer 2 - la fiecare 2 secunde");
        JButton clockButton = new JButton("Programeaza Timer 3");
        JButton stopButton = new JButton("Opreste toate timerele");

        timeField = new JTextField("18:00", 5);

        JPanel clockPanel = new JPanel();
        clockPanel.add(new JLabel("Ora (HH:mm):"));
        clockPanel.add(timeField);
        clockPanel.add(clockButton);

        buttonsPanel.add(delayButton);
        buttonsPanel.add(periodicButton);
        buttonsPanel.add(clockPanel);
        buttonsPanel.add(stopButton);

        add(buttonsPanel, BorderLayout.CENTER);

        // Zona de afisare a rezultatelor
        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setPreferredSize(new Dimension(550, 150));

        add(scrollPane, BorderLayout.SOUTH);

        // Initializarea managerului de timere
        timerManager = new TimerManager(message ->
                SwingUtilities.invokeLater(() -> {
                    output.append(message + "\n");
                    output.setCaretPosition(output.getDocument().getLength());
                })
        );

        // Actiunile butoanelor
        delayButton.addActionListener(e ->
                timerManager.startDelayTimer()
        );

        periodicButton.addActionListener(e ->
                timerManager.startPeriodicTimer()
        );

        clockButton.addActionListener(e ->
                timerManager.startClockTimer(timeField.getText().trim())
        );

        stopButton.addActionListener(e ->
                timerManager.stopAllTimers()
        );

        // Oprirea timerelor la inchiderea ferestrei
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                timerManager.stopAllTimers();
            }
        });
    }
}
