package PhysicsEngine;
import javax.swing.*;

public interface EditLocation {
    public JPanel mainFrame = new JPanel();

    public default void editObjectLocation(HardObject object, int x_coordinate, int y_coordinate, int height, int width) {
        object.setLocation(x_coordinate, y_coordinate);
        object.x_location = x_coordinate;
        object.y_location = y_coordinate;
        object.height = height;
        object.width = width;
        object.setSize(width, height);
    }

    public default void AddBallLocation(Ball ball, int x_coordinate, int y_coordinate) {
        ball.setLocation(x_coordinate, y_coordinate);
        ball.totalDisplacementx = ball.getLocation().getX();
        ball.totalDisplacementy = ball.getLocation().getY();
        ball.xPosition = (int) ball.getLocation().getX();
        ball.yPosition = (int) ball.getLocation().getY();
        mainFrame.add(ball);
    }

}
