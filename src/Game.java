import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;
		

public class Game {
	public static void collide(double radius, boolean collision, int balls, double[] balls_X, double[] balls_Y, 
		double[] balls_X_Vel, double[] balls_Y_Vel, double playerX, double player.playerY, double upperVelocity, double lowerVelocity,
		double score, long scoreTimer, long difficultyTimer) {

			double distance = Math.sqrt(Math.pow(balls_X[i] - playerX, 2) + Math.pow(balls_Y[i] - player.playerY, 2));
			if(distance < 2 * radius) {
				collision = true; }

			if(collision) {
				balls = 3;
			for(int i = 0; i < balls; i++) {
				balls_X[i] = Math.random();
				balls_Y[i] = Math.random();
				balls_X_Vel[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				balls_Y_Vel[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				score = 0;
				scoreTimer = System.currentTimeMillis();
				difficultyTimer = System.currentTimeMillis();
				playerX = 0.5;
				player.playerY = 0.5;
				}	
			}
	}

	public static void main(String[] args) {
		double lowerVelocity = 0.005;
		double upperVelocity = 0.01;
		int balls = 3;
		double radius = 0.025;
		int score = 0;
		int highScore = 0;

		Player player = new Player(0.5, 0.5, 0.01);
		Ball[] ballsArr = new Ball[balls];
		for (int i=0; i<balls; i++){
			ballsArr[i] = new Ball(Math.random(), Math.random()),
				Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity,
				Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity, radius);
		}
		}
		}
	
		StdDraw.enableDoubleBuffering();
		
		long scoreTimer = System.currentTimeMillis();
		long difficultyTimer = System.currentTimeMillis();
			
		
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				player.playerY = player.playerY + player.playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				player.playerY = player.playerY - player.playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				player.playerX = player.playerX - player.playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				player.playerX = player.playerX + player.playerSpeed;
			}
			
			if(player.playerX > 1) {
				player.playerX = 1;
			}
			if(player.playerX < 0) {
				player.playerX = 0;
			}
			if(player.playerY > 1) {
				player.playerY = 1;
			}
			if(player.playerY < 0) {
				player.playerY = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > scoreTimer + 1000) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				scoreTimer = now;
			}
			
			if(now > difficultyTimer + 10000) {
				balls++;
				double[] ballXnew = new double[balls];
				double[] ballYnew = new double[balls];
				double[] ballXVnew = new double[balls];
				double[] ballYVnew = new double[balls];
				for(int i = 0; i < balls - 1; i++) {
					ballXnew[i] = balls_X[i];
					ballYnew[i] = balls_Y[i];
					ballXVnew[i] = balls_X_Vel[i];
					ballYVnew[i] = balls_Y_Vel[i];
				}
				ballXnew[balls-1] = Math.random();
				ballYnew[balls-1] = Math.random();
				ballXVnew[balls-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				ballYVnew[balls-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				balls_X = ballXnew;
				balls_Y = ballYnew;
				balls_X_Vel = ballXVnew;
				balls_Y_Vel = ballYVnew;
				difficultyTimer = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < balls; i++) {
				StdDraw.filledCircle(balls_X[i], balls_Y[i], radius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerX, player.playerY, radius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}}

