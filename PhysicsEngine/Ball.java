package PhysicsEngine;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;
import static javax.swing.BorderFactory.createLineBorder;

public class Ball extends JLabel {
    //LOOKS OF THE BALL
    public double size;
    double mass;
    public int xPosition;
    public int yPosition;

    //PHYSICS OF THE BALL
    public double y_acceleration = 0;
    public double x_acceleration = 0;
    public double y_velocity = 0;
    double y_displacement = 0;
    public double x_velocity = 0;
    double x_displacement = xPosition;
    double totalDisplacementy = 0;
    double totalDisplacementx = 0;

    Ball(double Size, double Mass) {
        size = Size;
        mass = Mass;

        setBounds(xPosition, yPosition, (int) size, (int) size);
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(getBackground());
        g.fillOval(0, 0, getWidth(), getHeight());
    }
}
