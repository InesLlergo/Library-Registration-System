import javax.swing.*;
import java.util.Calendar;

public class Hora extends Thread {
    private JLabel label;

    public Hora(JLabel label) {
        this.label = label;
    }

    @Override
    public void run() {
        while (true) {
            Calendar c = Calendar.getInstance();
            label.setText(c.get(Calendar.HOUR) + ":" + c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}