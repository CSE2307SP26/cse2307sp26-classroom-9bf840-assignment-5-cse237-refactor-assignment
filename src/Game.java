import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void runGame() {
		double lowerLimitRandom = 0.005; // lower value of random
		double upperLimitRandom = 0.01; // upper value of random
		int enemyCount = 3; //enemy ball count
		int score = 0; //score
		int highScore = 0; //high score
		double xPosition = 0.5; //starting position
		double yPosition = 0.5; //starting position
		double positionIncrement = 0.01; //increment

		PlayerBall player = new PlayerBall(xPosition, yPosition, positionIncrement, positionIncrement);

		EnemyBall[] enemies = new EnemyBall[enemyCount];
		
		for(int i = 0; i < enemyCount; i++) {
			enemies[i].setXPosition(Math.random());
			enemies[i].setYPosition(Math.random());
			enemies[i].setXPositionIncrement(Math.random() * (upperLimitRandom - lowerLimitRandom) + lowerLimitRandom);
			enemies[i].setYPositionIncrement(Math.random() * (upperLimitRandom - lowerLimitRandom) + lowerLimitRandom);
		}
		
		StdDraw.enableDoubleBuffering();
		
		long scoreTime = System.currentTimeMillis(); //start time
		long addBallTime = System.currentTimeMillis(); //time to add ball
		
		while (true) {
			
			StdDraw.clear();
			boolean c = false; //collision flag
			for(int i = 0; i < enemyCount; i++) {
				
			
				enemies[i].setXPosition(enemies[i].getXPosition() + enemies[i].getXPositionIncrement());
				enemies[i].setYPosition(enemies[i].getYPosition() + enemies[i].getYPositionIncrement());
				if(bx[i] + r > 1 || bx[i] - r < 0) { 
					bxv[i] = -bxv[i];
				}
				if(bY[i] + r > 1 || bY[i] - r < 0) { 
					bYv[i] = -bYv[i];
				}
				for(int j = 0; j < b; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(bx[i] - bx[j], 2) + Math.pow(bY[i] - bY[j], 2));
						if(d < 2 * r) {
							bxv[i] = -bxv[i];
							bYv[i] = -bYv[i];
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(bx[i] - px, 2) + Math.pow(bY[i] - py, 2)); // distance between center points
				if(d < 2 * r) {
					c = true; // if collision
				}
			}
			
			if(c) {
				b = 3;
				for(int i = 0; i < b; i++) {
					bx[i] = Math.random();
					bY[i] = Math.random();
					bxv[i] = Math.random() * (upperLimitRandom - lowerLimitRandom) + lowerLimitRandom;
					bYv[i] = Math.random() * (upperLimitRandom - lowerLimitRandom) + lowerLimitRandom;
					s = 0;
					st = System.currentTimeMillis();
					dt = System.currentTimeMillis();
					px = 0.5;
					py = 0.5;
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				py = py + ps;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				py = py - ps;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				px = px - ps;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				px = px + ps;
			}
			
			if(px > 1) {
				px = 1;
			}
			if(px < 0) {
				px = 0;
			}
			if(py > 1) {
				py = 1;
			}
			if(py < 0) {
				py = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > st + 1000) {
				s++;
				if(s > hs) {
					hs = s;
				}
				st = now;
			}
			
			if(now > dt + 10000) { //add new ball
				b++;
				double[] ballXnew = new double[b];
				double[] ballYnew = new double[b];
				double[] ballXVnew = new double[b];
				double[] ballYVnew = new double[b];
				for(int i = 0; i < b - 1; i++) {
					ballXnew[i] = bx[i];
					ballYnew[i] = bY[i];
					ballXVnew[i] = bxv[i];
					ballYVnew[i] = bYv[i];
				}
				ballXnew[b-1] = Math.random();
				ballYnew[b-1] = Math.random();
				ballXVnew[b-1] = Math.random() * (upperLimitRandom - lowerLimitRandom) + lowerLimitRandom;
				ballYVnew[b-1] = Math.random() * (upperLimitRandom - lowerLimitRandom) + lowerLimitRandom;
				bx = ballXnew;
				bY = ballYnew;
				bxv = ballXVnew;
				bYv = ballYVnew;
				dt = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < b; i++) {
				StdDraw.filledCircle(bx[i], bY[i], r);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(px, py, r);
			StdDraw.text(0.5, 0.1, "Score: " + s + " High Score: " + hs);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
	public static void main(String[] args) {
		runGame();
	}
}
