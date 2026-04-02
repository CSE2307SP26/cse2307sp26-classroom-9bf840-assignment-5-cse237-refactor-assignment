import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void main(String[] args) {
		double lowerVelocity = 0.005;
		double upperVelocity = 0.01;
		int balls = 3;
		double radius = 0.025;
		int score = 0;
		int highScore = 0;
		double positionX = 0.5;
		double positionY = 0.5;
		double positionS = 0.01;
		double[] ballX = new double[balls];
		double[] ballY = new double[balls];
		double[] ballXVelocity = new double[balls];
		double[] ballYVelocity = new double[balls];
		
		StdDraw.enableDoubleBuffering();
		
		long st = System.currentTimeMillis();
		long dt = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean c = false;
			for(int i = 0; i < balls; i++) {
				
				ballX[i] = ballX[i] + ballXVelocity[i];
				ballY[i] = ballY[i] + ballYVelocity[i];
				if(ballX[i] + radius > 1 || ballX[i] - radius < 0) { 
					ballXVelocity[i] = -ballXVelocity[i];
				}
				if(ballY[i] + radius > 1 || ballY[i] - radius < 0) { 
					ballYVelocity[i] = -ballYVelocity[i];
				}
				for(int j = 0; j < balls; j++) {
					if(i != j) {
						double distanceBetweenBallXAndY = Math.sqrt(Math.pow(ballX[i] - ballX[j], 2) + Math.pow(ballY[i] - ballY[j], 2));
						if(distanceBetweenBallXAndY < 2 * radius) {
							ballXVelocity[i] = -ballXVelocity[i];
							ballYVelocity[i] = -ballYVelocity[i];
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(ballX[i] - positionX, 2) + Math.pow(ballY[i] - positionY, 2));
				if(d < 2 * radius) {
					c = true;
				}
			}
			
			if(c) {
				balls = 3;
				for(int i = 0; i < balls; i++) {
					ballX[i] = Math.random();
					ballY[i] = Math.random();
					ballXVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
					ballYVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
					score = 0;
					st = System.currentTimeMillis();
					dt = System.currentTimeMillis();
					positionX = 0.5;
					positionY = 0.5;
				}
				
				
			}
			
			
			if(positionX > 1) {
				positionX = 1;
			}
			if(positionX < 0) {
				positionX = 0;
			}
			if(positionY > 1) {
				positionY = 1;
			}
			if(positionY < 0) {
				positionY = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > st + 1000) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				st = now;
			}
			
			if(now > dt + 10000) {
				balls++;
				double[] ballXnew = new double[balls];
				double[] ballYnew = new double[balls];
				double[] ballXVnew = new double[balls];
				double[] ballYVnew = new double[balls];
				for(int i = 0; i < balls - 1; i++) {
					ballXnew[i] = ballX[i];
					ballYnew[i] = ballY[i];
					ballXVnew[i] = ballXVelocity[i];
					ballYVnew[i] = ballYVelocity[i];
				}
				ballXnew[balls-1] = Math.random();
				ballYnew[balls-1] = Math.random();
				ballXVnew[balls-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				ballYVnew[balls-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				ballX = ballXnew;
				ballY = ballYnew;
				ballXVelocity = ballXVnew;
				ballYVelocity = ballYVnew;
				dt = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < balls; i++) {
				StdDraw.filledCircle(ballX[i], ballY[i], radius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(positionX, positionY, radius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
