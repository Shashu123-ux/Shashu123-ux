package main;
import javax.swing.*;
import ui.AppFrame;
import ui.SplashScreen;
public class Application { public static void main(String[] args){SwingUtilities.invokeLater(()->{try{UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());}catch(Exception ignored){} new SplashScreen().showFor(()->new AppFrame().setVisible(true));});} }
