import java.awt.*;
import javax.swing.*;

public class TestTwoTabs {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(800, 600);
        
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        
        JPanel collegeTab = new JPanel(new BorderLayout());
        collegeTab.setPreferredSize(new Dimension(540, 60));
        
        GridBagConstraints gbc1 = new GridBagConstraints();
        gbc1.gridx = 0;
        gbc1.gridy = 0;
        gbc1.insets = new Insets(0, 0, 25, 0); // 25px gap between tabs
        centerWrapper.add(collegeTab, gbc1);
        
        JPanel loginCard = new JPanel(null);
        loginCard.setPreferredSize(new Dimension(400, 310));
        
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.gridx = 0;
        gbc2.gridy = 1;
        centerWrapper.add(loginCard, gbc2);
        
        f.setContentPane(centerWrapper);
        f.addNotify();
        f.validate();
        
        System.out.println("CollegeTab in 800x600: y=" + collegeTab.getY() + ", h=" + collegeTab.getHeight());
        System.out.println("LoginCard in 800x600: y=" + loginCard.getY() + ", h=" + loginCard.getHeight());
        System.out.println("Gap between them: " + (loginCard.getY() - (collegeTab.getY() + collegeTab.getHeight())));
    }
}
