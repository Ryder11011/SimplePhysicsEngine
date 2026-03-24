package PhysicsEngine;
import javax.swing.*;
import java.awt.*;

public class Background extends EnvironmentPhysics implements EditLocation {
    //FOR THE GUI AND THE LOOKS AND STUFF
    public JFrame Frame = new JFrame();

    public void createObject(int number) {
        numberOfObjects = new HardObject[number];

        for (int i = 0; i < number; i++) {
            HardObject object = new HardObject(100, 100, 500, 500);
            numberOfObjects[i] = object;
            mainFrame.add(object);
        }
    }

    public void createBall(int number) {
        numberOfBalls = new Ball[number];
        for (int i = 0; i < number; i++) {
            Ball ballObject;
            ballObject = new Ball(40, 10);
            numberOfBalls[i] = ballObject;
        }
    }

    public void gui(int width, int height) {
        Frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        Frame.setSize(width, height);
        Frame.setVisible(true);
        Frame.setLayout(null);
        mainFrame.setSize(width, height);
        mainFrame.setVisible(true);
        mainFrame.setLayout(null);
        mainFrame.setBackground(Color.white);
        mainFrame.setForeground(Color.white);
        Frame.add(mainFrame);
        frameHeight = Frame.getContentPane().getHeight();
        frameWidth = Frame.getContentPane().getWidth();
    }
}