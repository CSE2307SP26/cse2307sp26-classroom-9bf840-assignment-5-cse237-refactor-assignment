import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class DodgeGame {

	public static void main(String[] args) {
		double minBallSpeed = 0.005;
		double maxBallSpeed = 0.01;
		int ballCount = 3;
		double radius = 0.025;
		int score = 0;
		int highScore = 0;
		double playerX = 0.5;
		double playerY = 0.5;
		double playerSpeed = 0.01;
		Ball[] balls = new Ball[ballCount];

		initializeBalls(balls, ballCount, minBallSpeed, maxBallSpeed);

		StdDraw.enableDoubleBuffering();

		long scoreTimerStart = System.currentTimeMillis();
		long difficultyTimerStart = System.currentTimeMillis();

		while (true) {

			StdDraw.clear();
			boolean collisionDetected = false;
			for (int i = 0; i < ballCount; i++) {

				balls[i].x = balls[i].x + balls[i].xVelocity;
				balls[i].y = balls[i].y + balls[i].yVelocity;

				if (balls[i].x + radius > 1 || balls[i].x - radius < 0) {
					balls[i].xVelocity = -balls[i].xVelocity;
				}
				if (balls[i].y + radius > 1 || balls[i].y - radius < 0) {
					balls[i].yVelocity = -balls[i].yVelocity;
				}

				for (int j = 0; j < ballCount; j++) {
					if (i != j) {
						double distance = calculateDistance(balls[i].x, balls[i].y, balls[j].x, balls[j].y);
						if (distance < 2 * radius) {
							balls[i].xVelocity = -balls[i].xVelocity;
							balls[i].yVelocity = -balls[i].yVelocity;
						}
					}
				}

				double distance = calculateDistance(balls[i].x, balls[i].y, playerX, playerY);
				if (distance < 2 * radius) {
					collisionDetected = true;
				}
			}

			if (collisionDetected) {
				ballCount = 3;
				balls = new Ball[ballCount];
				initializeBalls(balls, ballCount, minBallSpeed, maxBallSpeed);

				score = 0;
				scoreTimerStart = System.currentTimeMillis();
				difficultyTimerStart = System.currentTimeMillis();
				playerX = 0.5;
				playerY = 0.5;
			}

			if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				playerY = playerY + playerSpeed;
			}
			if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				playerY = playerY - playerSpeed;
			}
			if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				playerX = playerX - playerSpeed;
			}
			if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				playerX = playerX + playerSpeed;
			}

			if (playerX > 1) {
				playerX = 1;
			}
			if (playerX < 0) {
				playerX = 0;
			}
			if (playerY > 1) {
				playerY = 1;
			}
			if (playerY < 0) {
				playerY = 0;
			}

			long currentTime = System.currentTimeMillis();
			if (currentTime > scoreTimerStart + 1000) {
				score++;
				if (score > highScore) {
					highScore = score;
				}
				scoreTimerStart = currentTime;
			}

			if (currentTime > difficultyTimerStart + 10000) {
				ballCount++;
				Ball[] newBalls = new Ball[ballCount];
				for (int i = 0; i < ballCount - 1; i++) {
					newBalls[i] = balls[i];
				}
				newBalls[ballCount - 1] = new Ball(minBallSpeed, maxBallSpeed);
				balls = newBalls;
				difficultyTimerStart = currentTime;
			}

			drawBalls(balls, ballCount, radius);

			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerX, playerY, radius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);

			StdDraw.show();
			StdDraw.pause(10);
		}
	}

	private static void initializeBalls(Ball[] balls, int ballCount, double minBallSpeed, double maxBallSpeed) {
		for (int i = 0; i < ballCount; i++) {
			balls[i] = new Ball(minBallSpeed, maxBallSpeed);
		}
	}

	private static double calculateDistance(double x1, double y1, double x2, double y2) {
		return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
	}

	private static void drawBalls(Ball[] balls, int ballCount, double radius) {
		StdDraw.setPenColor(Color.red);
		for (int i = 0; i < ballCount; i++) {
			StdDraw.filledCircle(balls[i].x, balls[i].y, radius);
		}
	}
}

class Ball {
	double x;
	double y;
	double xVelocity;
	double yVelocity;

	Ball(double minBallSpeed, double maxBallSpeed) {
		x = Math.random();
		y = Math.random();
		xVelocity = Math.random() * (maxBallSpeed - minBallSpeed) + minBallSpeed;
		yVelocity = Math.random() * (maxBallSpeed - minBallSpeed) + minBallSpeed;
	}
}