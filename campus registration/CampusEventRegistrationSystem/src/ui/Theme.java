package ui;
import javax.swing.*; import java.awt.*;
public final class Theme {
    public static final Color NAVY=new Color(24,45,78), BLUE=new Color(31,111,190), LIGHT=new Color(244,247,251), GREEN=new Color(38,140,92);
    private Theme(){}
    public static JButton button(String text){JButton b=new JButton(text);b.setForeground(Color.WHITE);b.setBackground(BLUE);b.setFocusPainted(false);b.setBorderPainted(false);b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));b.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseEntered(java.awt.event.MouseEvent e){b.setBackground(NAVY);}public void mouseExited(java.awt.event.MouseEvent e){b.setBackground(BLUE);}});return b;}
    public static void field(JTextField f){f.setMaximumSize(new Dimension(300,34));}
}
