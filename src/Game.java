
import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	// helper method for distance
	public static double distance(double x1, double y1, double x2, double y2) {
		return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
	}

	public static void main(String[] args) {
		//renamed all variable
		double minSpeed = 0.005;
		double maxSpeed = 0.01;
		int ballCount = 3;
		double ballRadius = 0.025;
		int score = 0;
		int highScore = 0;
		double playerX = 0.5;
		double playerY = 0.5;
		double playerSpeed = 0.01;

		double[] ballX = new double[ballCount];
		double[] ballY = new double[ballCount];
		double[] ballXV = new double[ballCount];
		double[] ballYV = new double[ballCount];

		for (int i = 0; i < ballCount; i++) {
			ballX[i] = Math.random();
			ballY[i] = Math.random();
			ballXV[i] = Math.random() * (maxSpeed - minSpeed) + minSpeed;
			ballYV[i] = Math.random() * (maxSpeed - minSpeed) + minSpeed;
		}

		StdDraw.enableDoubleBuffering();

		long scoreTimer = System.currentTimeMillis();
		long difficultyTimer = System.currentTimeMillis();

		while (true) {
			StdDraw.clear();
			boolean collision = false;

			for (int i = 0; i < ballCount; i++) {
				ballX[i] = ballX[i] + ballXV[i];
				ballY[i] = ballY[i] + ballYV[i];

				if (ballX[i] + ballRadius > 1 || ballX[i] - ballRadius < 0) {
					ballXV[i] = -ballXV[i];
				}
				if (ballY[i] + ballRadius > 1 || ballY[i] - ballRadius < 0) {
					ballYV[i] = -ballYV[i];
				}

				for (int j = 0; j < ballCount; j++) {
					if (i != j) {
						double d = distance(ballX[i], ballY[i], ballX[j], ballY[j]);
						if (d < 2 * ballRadius) {
							ballXV[i] = -ballXV[i];
							ballYV[i] = -ballYV[i];
						}
					}
				}

				double d = distance(ballX[i], ballY[i], playerX, playerY);
				if (d < 2 * ballRadius) {
					collision = true;
				}
			}

			if (collision) {
				ballCount = 3;
				ballX = new double[ballCount];
				ballY = new double[ballCount];
				ballXV = new double[ballCount];
				ballYV = new double[ballCount];

				for (int i = 0; i < ballCount; i++) {
					ballX[i] = Math.random();
					ballY[i] = Math.random();
					ballXV[i] = Math.random() * (maxSpeed - minSpeed) + minSpeed;
					ballYV[i] = Math.random() * (maxSpeed - minSpeed) + minSpeed;
				}

				score = 0;
				scoreTimer = System.currentTimeMillis();
				difficultyTimer = System.currentTimeMillis();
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

			long now = System.currentTimeMillis();

			if (now > scoreTimer + 1000) {
				score++;
				if (score > highScore) {
					highScore = score;
				}
				scoreTimer = now;
			}

			if (now > difficultyTimer + 10000) {
				ballCount++;

				double[] ballXnew = new double[ballCount];
				double[] ballYnew = new double[ballCount];
				double[] ballXVnew = new double[ballCount];
				double[] ballYVnew = new double[ballCount];

				for (int i = 0; i < ballCount - 1; i++) {
					ballXnew[i] = ballX[i];
					ballYnew[i] = ballY[i];
					ballXVnew[i] = ballXV[i];
					ballYVnew[i] = ballYV[i];
				}

				ballXnew[ballCount - 1] = Math.random();
				ballYnew[ballCount - 1] = Math.random();
				ballXVnew[ballCount - 1] = Math.random() * (maxSpeed - minSpeed) + minSpeed;
				ballYVnew[ballCount - 1] = Math.random() * (maxSpeed - minSpeed) + minSpeed;

				ballX = ballXnew;
				ballY = ballYnew;
				ballXV = ballXVnew;
				ballYV = ballYVnew;

				difficultyTimer = now;
			}

			StdDraw.setPenColor(Color.red);
			for (int i = 0; i < ballCount; i++) {
				StdDraw.filledCircle(ballX[i], ballY[i], ballRadius);
			}

			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerX, playerY, ballRadius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);

			StdDraw.show();
			StdDraw.pause(10);
			//
		}
	}
}