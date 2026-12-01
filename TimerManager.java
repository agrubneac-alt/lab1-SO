
import java.util.Timer;
import java.util.TimerTask;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.function.Consumer;

public class TimerManager {

    private Timer delayTimer;
    private Timer periodicTimer;
    private Timer clockTimer;

    private final Consumer<String> logger;

    public TimerManager(Consumer<String> logger) {
        this.logger = logger;
    }

    // 1. Timer cu intarziere de 5 secunde
    public void startDelayTimer() {
        stopDelayTimer();

        delayTimer = new Timer();

        delayTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                logger.accept("Timer 1: Au trecut 5 secunde!");
                delayTimer.cancel();
            }
        }, 5000);

        logger.accept("Timer 1 pornit. Asteptare 5 secunde...");
    }

    // 2. Timer repetitiv la fiecare 2 secunde
    public void startPeriodicTimer() {
        stopPeriodicTimer();

        periodicTimer = new Timer();

        periodicTimer.scheduleAtFixedRate(new TimerTask() {
            int counter = 0;

            @Override
            public void run() {
                counter++;
                logger.accept("Timer 2: Executia nr. " + counter);
            }
        }, 0, 2000);

        logger.accept("Timer 2 pornit. Perioada: 2 secunde.");
    }

    // 3. Timer programat la o ora stabilita
    public void startClockTimer(String timeText) {
        stopClockTimer();

        try {
            LocalTime selectedTime = LocalTime.parse(timeText);

            LocalDateTime now = LocalDateTime.now();
            LocalDateTime target = now.withHour(selectedTime.getHour())
                    .withMinute(selectedTime.getMinute())
                    .withSecond(0)
                    .withNano(0);

            // Daca ora a trecut, programam pentru ziua urmatoare
            if (!target.isAfter(now)) {
                target = target.plusDays(1);
            }

            long delay = Duration.between(now, target).toMillis();

            clockTimer = new Timer();

            clockTimer.schedule(new TimerTask() {
                @Override
                public void run() {
                    logger.accept("Timer 3: A sosit ora programata!");
                    clockTimer.cancel();
                }
            }, delay);

            logger.accept("Timer 3 programat pentru: " + selectedTime);

        } catch (Exception e) {
            logger.accept("Format incorect! Introduceti ora HH:mm.");
        }
    }

    // Oprirea primului timer
    public void stopDelayTimer() {
        if (delayTimer != null) {
            delayTimer.cancel();
            delayTimer = null;
        }
    }

    // Oprirea celui de-al doilea timer
    public void stopPeriodicTimer() {
        if (periodicTimer != null) {
            periodicTimer.cancel();
            periodicTimer = null;
        }
    }

    // Oprirea celui de-al treilea timer
    public void stopClockTimer() {
        if (clockTimer != null) {
            clockTimer.cancel();
            clockTimer = null;
        }
    }

    // Oprirea tuturor timerelor
    public void stopAllTimers() {
        stopDelayTimer();
        stopPeriodicTimer();
        stopClockTimer();

        logger.accept("Toate timerele au fost oprite.");
    }
}
