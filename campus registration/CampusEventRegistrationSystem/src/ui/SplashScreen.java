package ui;
import javax.swing.*;import java.awt.*;
public class SplashScreen extends JWindow {
    public SplashScreen(){JPanel p=new JPanel(new GridBagLayout());p.setBackground(Theme.NAVY);JLabel title=new JLabel("CAMPUS EVENT\nREGISTRATION SYSTEM",SwingConstants.CENTER);title.setForeground(Color.WHITE);title.setFont(new Font("SansSerif",Font.BOLD,26));p.add(title);add(p);setSize(520,260);setLocationRelativeTo(null);}
    public void showFor(Runnable next) {
        setVisible(true);
        Timer timer = new Timer(1600, e -> { dispose(); next.run(); });
        timer.setRepeats(false);
        timer.start();
    }
}
