import java.awt.*;
import javax.swing.*;

public class TestCenter3 {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(800, 600);
        
        JPanel bgPanel = new JPanel(new BorderLayout());
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(0, 95));
        bgPanel.add(headerPanel, BorderLayout.NORTH);
        
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        
        JPanel card = new JPanel(null);
        card.setPreferredSize(new Dimension(320, 330));
        centerWrapper.add(card, new GridBagConstraints());
        
        bgPanel.add(centerWrapper, BorderLayout.CENTER);
        f.setContentPane(bgPanel);
        f.addNotify();
        f.validate();
        
        System.out.println("Card in 800x600: x=" + card.getX() + ", y=" + card.getY() + ", w=" + card.getWidth() + ", h=" + card.getHeight());
        
        f.setSize(1920, 1080);
        f.validate();
        System.out.println("Card in 1920x1080: x=" + card.getX() + ", y=" + card.getY() + ", w=" + card.getWidth() + ", h=" + card.getHeight());
    }
}
