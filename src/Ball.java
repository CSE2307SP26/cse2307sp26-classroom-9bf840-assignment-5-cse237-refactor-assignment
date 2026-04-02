import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Ball {

    public static void initializeGameBalls(double[] balls_X, double[] balls_Y, double[] balls_X_Velocity,double[] balls_Y_Velocity, double lowerVelocity, double upperVelocity, int numballs) {

		for (int i = 0; i < numballs; i++) {
			balls_X[i] = Math.random();
			balls_Y[i] = Math.random();
			balls_X_Velocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
			balls_Y_Velocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
		}
	}


    public static void moveBalls(double[] balls_X, double[] balls_Y, double[] balls_X_Velocity, double[] balls_Y_Velocity, double radius, int numballs) {

		for (int i = 0; i < numballs; i++) {
			balls_X[i] = balls_X[i] + balls_X_Velocity[i];
			balls_Y[i] = balls_Y[i] + balls_Y_Velocity[i];

			if (balls_X[i] + radius > 1 || balls_X[i] - radius < 0) {
				balls_X_Velocity[i] = -balls_X_Velocity[i];
			}
			if (balls_Y[i] + radius > 1 || balls_Y[i] - radius < 0) {
				balls_Y_Velocity[i] = -balls_Y_Velocity[i];
			}
        }
	}

    public static void checkBallCollisions(double[] balls_X, double[] balls_Y, double[] balls_X_Velocity, double[] balls_Y_Velocity, double radius, int numballs) {
		for (int i = 0; i < numballs; i++) {
			for (int j = 0; j < numballs; j++) {
				if (i != j) {
					double d = Math.sqrt(Math.pow(balls_X[i] - balls_X[j], 2) + Math.pow(balls_Y[i] - balls_Y[j], 2));
					if (d < 2 * radius) {
						balls_X_Velocity[i] = -balls_X_Velocity[i];
						balls_Y_Velocity[i] = -balls_Y_Velocity[i];
					}
				}
			}
		}
	}

    public static boolean checkPlayerCollision(double[] balls_X, double[] balls_Y, double radius, int numballs,double playerX, double playerY) {

		for (int i = 0; i < numballs; i++) {
			double distance = Math.sqrt(Math.pow(balls_X[i] - playerX, 2) + Math.pow(balls_Y[i] - playerY, 2));
			if (distance < 2 * radius) {
				return true;
			}
		}
		return false;
	}
        
}


