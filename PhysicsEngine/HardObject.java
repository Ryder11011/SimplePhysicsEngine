package PhysicsEngine;
import javax.swing.*;
import java.awt.*;

public class HardObject extends JLabel {
    int height;
    int width;
    int x_location;
    int y_location;

    HardObject(int Width, int Height, int Xlocation, int Ylocation) {
        width = Width;
        height = Height;
        x_location = Xlocation;
        y_location = Ylocation;

        setOpaque(true);
        setLocation(x_location, y_location);
        setSize(width, height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillRect(0, 0, width, height);
    }
}