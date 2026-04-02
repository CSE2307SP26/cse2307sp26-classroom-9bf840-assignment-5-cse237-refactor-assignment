import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void main(String[] args) {
		double playerX = 0.5;
		double playerY = 0.5;
		double playerSpeed = 0.01;
		double lowerVelocity = 0.005;
		double upperVelocity = 0.01;
		int numballs = 3;
		double radius = 0.025;
		int score = 0;
		int high_Score = 0;

		Player player = new Player(playerX, playerY, playerSpeed);

		double[] balls_X = new double[numballs];
		double[] balls_Y = new double[numballs];
		double[] balls_X_Velocity = new double[numballs];
		double[] balls_Y_Velocity = new double[numballs];

		Ball.initializeGameBalls(balls_X, balls_Y, balls_X_Velocity, balls_Y_Velocity, lowerVelocity, upperVelocity,numballs);
		
		StdDraw.enableDoubleBuffering();
		
		long scoreTimer = System.currentTimeMillis();
		long difficulityTimer = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();

			Ball.moveBalls(balls_X, balls_Y, balls_X_Velocity, balls_Y_Velocity, radius, numballs);

			Ball.checkBallCollisions(balls_X, balls_Y, balls_X_Velocity, balls_Y_Velocity, radius, numballs);
			
			boolean collide = Ball.checkPlayerCollision(balls_X, balls_Y, radius, numballs, player.getPlayerX(), player.getPlayerY());

			if(collide) {
				player.resetPlayerPosition();
				score = 0;
				scoreTimer = System.currentTimeMillis();
				difficulityTimer = System.currentTimeMillis();
			
				Ball.initializeGameBalls(balls_X, balls_Y, balls_X_Velocity, balls_Y_Velocity, lowerVelocity,upperVelocity, numballs);
			}
			
			player.movePlayer();
			player.keepAllInBounds();
			
			
			long now = System.currentTimeMillis();
			if(now > scoreTimer + 1000) {
				score++;
				if(score > high_Score) {
					high_Score = score;
				}
				scoreTimer = now;
			}
			
			if(now > difficulityTimer + 10000) {
				numballs++;
				double[] ballXnew = new double[numballs];
				double[] ballYnew = new double[numballs];
				double[] ballXVnew = new double[numballs];
				double[] ballYVnew = new double[numballs];
				for(int i = 0; i < numballs - 1; i++) {
					ballXnew[i] = balls_X[i];
					ballYnew[i] = balls_Y[i];
					ballXVnew[i] = balls_X_Velocity[i];
					ballYVnew[i] = balls_Y_Velocity[i];
				}
				ballXnew[numballs-1] = Math.random();
				ballYnew[numballs-1] = Math.random();
				ballXVnew[numballs-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				ballYVnew[numballs-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				balls_X = ballXnew;
				balls_Y = ballYnew;
				balls_X_Velocity = ballXVnew;
				balls_Y_Velocity = ballYVnew;
				difficulityTimer = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < numballs; i++) {
				StdDraw.filledCircle(balls_X[i], balls_Y[i], radius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerX, playerY, radius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + high_Score);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
