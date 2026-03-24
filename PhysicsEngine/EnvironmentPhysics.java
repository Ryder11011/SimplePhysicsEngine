package PhysicsEngine;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EnvironmentPhysics {
    public double y_accelerationEnvironment = 800;//(9.81 * 500 / 0.109);
    public double x_accelerationEnvironment = 0;
    public double time = 0.016;
    int frameHeight;
    int frameWidth;
    public Ball[] numberOfBalls;
    public HardObject[] numberOfObjects;
    public int timeElapsed;
    public double dragPercentage = 0;
    public int energyLossPercentage = 0;
    public double velocityCap = 0;

    public void Ydisplacement(Ball ball) {
        double totalAcceleration = ball.y_acceleration + y_accelerationEnvironment;

        double y_value;
        ball.y_velocity += totalAcceleration * time;

        if (ball.y_velocity > velocityCap && velocityCap != 0) {
            ball.y_velocity = velocityCap;
        }

        ball.y_displacement = (ball.y_velocity * time) + (0.5 * totalAcceleration * time * time);
        ball.totalDisplacementy += ((int) ball.y_displacement);

        y_value = ball.totalDisplacementy;
        ball.yPosition = (int) y_value;
        ball.setLocation(ball.xPosition,ball.yPosition);
    }

    public void Xdisplacement(Ball ball) {
        double totalAcceleration = ball.x_acceleration + x_accelerationEnvironment;

        double x_value;
        ball.x_velocity += totalAcceleration * time;

        if (ball.x_velocity > velocityCap && velocityCap != 0) {
            ball.x_velocity = velocityCap;
        }

        ball.x_displacement = (ball.x_velocity * time) + (0.5 * totalAcceleration * time * time);
        ball.totalDisplacementx += (int) ball.x_displacement;

        x_value = ball.totalDisplacementx;
        ball.xPosition = (int) x_value;
        ball.setLocation(ball.xPosition, ball.yPosition);
    }

    public void event() {
        Timer fallAction = new Timer((int) (time * 1000), null);

        fallAction.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for (Ball ball: numberOfBalls) {
                    if (ball.getParent() != null) {
                        Ydisplacement(ball);
                        Xdisplacement(ball);
                        friction(ball);
                    }
                    action();

                    if (ball.yPosition >= (frameHeight - ball.getHeight())) {
                        ball.yPosition = (int) (frameHeight - ball.size);
                        ball.x_displacement = ball.xPosition;
                        ball.y_displacement = ball.yPosition;
                        ball.y_velocity = - Math.abs(ball.y_velocity);
                        ball.setLocation(ball.xPosition, ball.yPosition);
                        energyLoss(ball, false);
                    }
                    else if (ball.yPosition <= 0) {
                        ball.yPosition = 0;
                        ball.x_displacement = ball.xPosition;
                        ball.y_displacement = ball.yPosition;
                        ball.y_velocity = Math.abs(ball.y_velocity);
                        ball.setLocation(ball.xPosition, ball.yPosition);
                        energyLoss(ball, false);
                    }

                    if ((ball.xPosition + ball.size) >= frameWidth) {
                        ball.xPosition = (int)(frameWidth - ball.size);
                        ball.x_displacement = ball.xPosition;
                        ball.y_displacement = ball.yPosition;
                        ball.x_velocity = - Math.abs(ball.x_velocity);
                        ball.setLocation(ball.xPosition, ball.yPosition);
                        energyLoss(ball, true);
                    }
                    else if (ball.xPosition <= 0) {
                        ball.xPosition = 0;
                        ball.x_displacement = ball.xPosition;
                        ball.y_displacement = ball.yPosition;
                        ball.x_velocity = Math.abs(ball.x_velocity);
                        ball.setLocation(ball.xPosition, ball.yPosition);
                        energyLoss(ball, true);
                    }
                }
                collisionAction();
                timeElapsed++;
            }
        });
        fallAction.start();
    }

    //================== INTERACTIONS ======================================================================================
    public void collisionAction() {
        for (int i = 0; i < numberOfBalls.length; i++) {
            if (numberOfObjects != null) {
                if (numberOfBalls[i].getParent() != null) {
                    for (HardObject object : numberOfObjects) {
                        objectCollisionPhysics(numberOfBalls[i], object);
                    }
                }
            }
            for (int j = i + 1; j < numberOfBalls.length; j++) {
                if (numberOfBalls[i].getParent() != null && numberOfBalls[j].getParent() != null) {
                    if (checkCollision(numberOfBalls[i], numberOfBalls[j])) {
                        ballCollisionPhysics(numberOfBalls[i], numberOfBalls[j]);
                    }
                }
            }
        }
    }

    public void objectCollisionPhysics(Ball ball, HardObject object) {
        double objectHorizontalStart = object.getLocation().getX();
        double objectHorizontalEnd = object.getLocation().getX() + object.getSize().getWidth();
        double objectVerticalStart = object.getLocation().getY();
        double objectVerticalEnd = object.getLocation().getY() + object.getSize().getHeight();
        double ballCenterX = centerX(ball);
        double ballCenterY = centerY(ball);
        double x_distance;
        double y_distance;
        double distance;
        double angle;
        double angularVelocity;

        if (ballCenterX > objectHorizontalStart && ballCenterX < objectHorizontalEnd) {
            if (ballCenterY < objectVerticalStart && ball.y_velocity > 0) {
                y_distance = objectVerticalStart - ballCenterY;
                if (y_distance <= ball.size / 2) {
                    ball.yPosition = (int) objectVerticalStart - (int) ball.size;
                    ball.totalDisplacementy = ball.yPosition;
                    ball.setLocation(ball.xPosition, ball.yPosition);
                    ball.y_velocity = - ball.y_velocity;
                }
            }
            else if (ballCenterY > objectVerticalEnd && ball.y_velocity < 0) {
                y_distance = ballCenterY - objectVerticalEnd;
                if (y_distance <= ball.size / 2) {
                    ball.yPosition = (int) objectVerticalEnd;
                    ball.setLocation(ball.xPosition, ball.yPosition);
                    ball.totalDisplacementy = ball.yPosition;
                    ball.y_velocity = - ball.y_velocity;
                }
            }
        }
        else if (ballCenterY > objectVerticalStart && ballCenterY < objectVerticalEnd) {
            if (ballCenterX < objectHorizontalStart && ball.x_velocity > 0) {
                x_distance = objectHorizontalStart - ballCenterX;
                if (x_distance <= ball.size / 2) {
                    ball.xPosition = (int) objectHorizontalStart - (int) ball.size;
                    ball.totalDisplacementx = ball.xPosition;
                    ball.setLocation(ball.xPosition, ball.yPosition);
                    ball.x_velocity = - ball.x_velocity;
                }
            }
            else if (ballCenterX > objectHorizontalEnd && ball.x_velocity < 0) {
                x_distance = ballCenterX - objectHorizontalEnd;
                if (x_distance <= ball.size / 2) {
                    ball.xPosition = (int) objectHorizontalEnd;
                    ball.totalDisplacementx = ball.xPosition;
                    ball.setLocation(ball.xPosition, ball.yPosition);
                    ball.x_velocity = - ball.x_velocity;
                }
            }
        }

        if (ballCenterX <= objectHorizontalStart && ballCenterY <= objectVerticalStart) {
            x_distance = objectHorizontalStart - ballCenterX;
            y_distance = objectVerticalStart - ballCenterY;
            angle = Math.atan2(y_distance, x_distance);
            distance = Math.sqrt((x_distance * x_distance) + (y_distance * y_distance));
            if (distance <= ball.size / 2) {
                angularVelocity = Math.sqrt((ball.x_velocity * ball.x_velocity) + (ball.y_velocity * ball.y_velocity));
                ball.x_velocity = - (angularVelocity * Math.sin(angle));
                ball.y_velocity = - (angularVelocity * Math.cos(angle));
            }
        }
        else if (ballCenterX >= objectHorizontalEnd && ballCenterY <= objectVerticalStart) {
            x_distance = ballCenterX - objectHorizontalEnd;
            y_distance = objectVerticalStart - ballCenterY;
            angle = Math.atan2(y_distance, x_distance);
            distance = Math.sqrt((x_distance * x_distance) + (y_distance * y_distance));
            if (distance <= ball.size / 2) {
                angularVelocity = Math.sqrt((ball.x_velocity * ball.x_velocity) + (ball.y_velocity * ball.y_velocity));
                ball.x_velocity =  (angularVelocity * Math.sin(angle));
                ball.y_velocity = - (angularVelocity * Math.cos(angle));
            }
        }
        else if (ballCenterX <= objectHorizontalStart && ballCenterY >= objectVerticalEnd) {
            x_distance = objectHorizontalStart - ballCenterX;
            y_distance = ballCenterY - objectVerticalEnd;
            angle = Math.atan2(y_distance, x_distance);
            distance = Math.sqrt((x_distance * x_distance) + (y_distance * y_distance));
            if (distance <= ball.size / 2) {
                angularVelocity = Math.sqrt((ball.x_velocity * ball.x_velocity) + (ball.y_velocity * ball.y_velocity));
                ball.x_velocity = - (angularVelocity * Math.sin(angle));
                ball.y_velocity =   (angularVelocity * Math.cos(angle));
            }
        }
        else if (ballCenterX >= objectHorizontalEnd && ballCenterY >= objectVerticalEnd) {
            x_distance = ballCenterX - objectHorizontalEnd;
            y_distance = ballCenterY - objectVerticalEnd;
            angle = Math.atan2(y_distance, x_distance);
            distance = Math.sqrt((x_distance * x_distance) + (y_distance * y_distance));
            if (distance <= ball.size / 2) {
                angularVelocity = Math.sqrt((ball.x_velocity * ball.x_velocity) + (ball.y_velocity * ball.y_velocity));
                ball.x_velocity =  (angularVelocity * Math.sin(angle));
                ball.y_velocity =  (angularVelocity * Math.cos(angle));
            }
        }
    }

    public void ballCollisionPhysics(Ball ball1, Ball ball2) {

        double xdistance = centerX(ball1) - centerX(ball2);
        double ydistance = centerY(ball1) - centerY(ball2);
        double CollisionAngle = Math.atan2(ydistance, xdistance);

        double normalBall1velocity = ball1.x_velocity * Math.cos(CollisionAngle) + ball1.y_velocity * Math.sin(CollisionAngle);
        double tanBall1velocity = -ball1.x_velocity * Math.sin(CollisionAngle) + ball1.y_velocity * Math.cos(CollisionAngle);

        double normalBall2velocity = ball2.x_velocity * Math.cos(CollisionAngle) + ball2.y_velocity * Math.sin(CollisionAngle);
        double tanBall2velocity = -ball2.x_velocity * Math.sin(CollisionAngle) + ball2.y_velocity * Math.cos(CollisionAngle);

        double NewnormalBall1velocity = (((ball1.mass - ball2.mass)/(ball1.mass + ball2.mass)) * normalBall1velocity) + (((2 * ball2.mass)/(ball1.mass + ball2.mass)) * normalBall2velocity);
        double NewnormalBall2velocity = (((ball2.mass - ball1.mass)/(ball1.mass + ball2.mass)) * normalBall2velocity) + (((2 * ball1.mass)/(ball1.mass + ball2.mass)) * normalBall1velocity);

        ball1.x_velocity = (NewnormalBall1velocity * Math.cos(CollisionAngle)) - (tanBall1velocity * Math.sin(CollisionAngle));
        ball1.y_velocity = (NewnormalBall1velocity * Math.sin(CollisionAngle)) + (tanBall1velocity * Math.cos(CollisionAngle));

        ball2.x_velocity = (NewnormalBall2velocity * Math.cos(CollisionAngle)) - (tanBall2velocity * Math.sin(CollisionAngle));
        ball2.y_velocity = (NewnormalBall2velocity * Math.sin(CollisionAngle)) + (tanBall2velocity * Math.cos(CollisionAngle));


        resetPosition(ball1, ball2);
//        energyLossOnCollision = ((double) 5 / 100) * ball1.x_velocity;
//        ball1.x_velocity -= energyLossOnCollision;
//
//        energyLossOnCollision = ((double) 5 / 100) * ball1.y_velocity;
//        ball1.y_velocity -= energyLossOnCollision;
//
//        energyLossOnCollision = ((double) 5 / 100) * ball2.x_velocity;
//        ball2.x_velocity -= energyLossOnCollision;
//
//        energyLossOnCollision = ((double) 5 / 100) * ball2.y_velocity;
//        ball2.y_velocity -= energyLossOnCollision;
    }


    public Boolean checkCollision(Ball ball1, Ball ball2) {
        double expectedDistance = (ball1.size / 2) + (ball2.size / 2);
        double actualDistance;
        double Xdistance;
        double Ydistance;

        Xdistance = Math.abs(centerX(ball1) - centerX(ball2));
        Ydistance = Math.abs(centerY(ball1) - centerY(ball2));

        actualDistance = Math.sqrt((Xdistance * Xdistance) + (Ydistance * Ydistance));
        return actualDistance <= expectedDistance;
    }

    public double centerX(Ball ball) {
        return (ball.getLocation().getX()) + (ball.size / 2);
    }

    public double centerY(Ball ball) {
        return (ball.getLocation().getY()) + (ball.size / 2);
    }

    public void resetPosition(Ball ball1, Ball ball2) {
        double expectedDistance = (ball1.size / 2) + (ball2.size / 2);
        double actualDistance;
        double difference;
        double Xdistance;
        double Ydistance;
        double angle;

        Xdistance = centerX(ball1) - centerX(ball2);
        Ydistance = centerY(ball1) - centerY(ball2);
        angle = Math.atan2(Ydistance, Xdistance);

        actualDistance = Math.sqrt((Xdistance * Xdistance) + (Ydistance * Ydistance));
        difference = expectedDistance - actualDistance;

        double correctionX = (Math.cos(angle) * difference);
        double correctionY = (Math.sin(angle) * difference);

        ball1.xPosition = (int) (ball1.xPosition + (correctionX / 2));
        ball1.yPosition = (int) (ball1.yPosition + (correctionY / 2));
        ball1.setLocation(ball1.xPosition, ball1.yPosition);
        ball1.totalDisplacementx = ball1.xPosition;
        ball1.totalDisplacementy = ball1.yPosition;

        ball2.xPosition = (int) (ball2.xPosition - (correctionX / 2));
        ball2.yPosition = (int) (ball2.yPosition - (correctionY / 2));
        ball2.setLocation(ball2.xPosition, ball2.yPosition);
        ball2.totalDisplacementx = ball2.xPosition;
        ball2.totalDisplacementy = ball2.yPosition;
    }

    public void friction(Ball ball) {
        double x_velocityReduction = ball.x_velocity * (dragPercentage / 100);
        double y_velocityReduction = ball.y_velocity * (dragPercentage / 100);

        ball.x_velocity -= x_velocityReduction;
        ball.y_velocity -= y_velocityReduction;
    }


    public void energyLoss(Ball ball, boolean x_axis) {
        if (x_axis) {
            double x_velocityReduction = ball.x_velocity * ((double) energyLossPercentage / 100);
            ball.x_velocity -= x_velocityReduction;
        }
        else {
            double y_velocityReduction = ball.y_velocity * ((double) energyLossPercentage / 100);
            ball.y_velocity -= y_velocityReduction;
        }
    }

    public void action() {};
}