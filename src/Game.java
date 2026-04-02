import java.awt.Color;

import edu.princeton.cs.introcs.StdDraw;

public class Game {
	
	public static void updatePosition(Ball ball) {
		ball.xPosition += ball.xVelocity;
		ball.yPosition += ball.yVelocity;
		if(ball.xPosition + ball.radius > 1 || ball.xPosition - ball.radius < 0) { 
			ball.xVelocity = -ball.xVelocity;
		}
		if(ball.yPosition + ball.radius > 1 || ball.yPosition - ball.radius < 0) { 
			ball.yVelocity = -ball.yVelocity;
		}
	}

	public static void switchVelocity(Ball ball) {
		ball.xVelocity = -ball.xVelocity;
		ball.yVelocity = -ball.yVelocity;
	}

	public static void calculateDistance(Ball ball1, Ball ball2) {
		ball1.distance = Math.sqrt(Math.pow(ball1.xPosition - ball2.xPosition, 2) + Math.pow(ball1.yPosition - ball2.yPosition, 2));
	}

	public static void main(String[] args) {
		double lowestVelocity = 0.005;
		int numberOfBalls = 3;
		int score = 0;
		int highScore = 0;
		Ball[] balls = new Ball[numberOfBalls];
		Player player = new Player(0.5, 0.5, 0.025, 0.01);
		
		for(int i = 0; i < numberOfBalls; i++) {
			balls[i] = new Ball(Math.random(), Math.random(), Math.random() * (lowestVelocity) + lowestVelocity, Math.random() * (lowestVelocity) + lowestVelocity, 0.025);
		}
		
		StdDraw.enableDoubleBuffering();
		
		long startTime = System.currentTimeMillis();
		long changeInTime = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			player.pressesKey();
			boolean inContact = false;
			for(int i = 0; i < numberOfBalls; i++) {
				
				updatePosition(balls[i]);
				if(balls[i].xPosition + balls[i].radius > 1 || balls[i].xPosition - balls[i].radius < 0) { 
					switchVelocity(balls[i]);
				}
				if(balls[i].yPosition + balls[i].radius > 1 || balls[i].yPosition - balls[i].radius < 0) { 
					switchVelocity(balls[i]);
				}
				for(int j = 0; j < numberOfBalls; j++) {
					if(i != j) {
						calculateDistance(balls[i], balls[j]);
						if(balls[i].distance < 2 * balls[i].radius) {
							switchVelocity(balls[i]);
						}
					}
				}
				
				calculateDistance(balls[i], new Ball(player.xPosition, player.yPosition, 0, 0, player.radius));
				if(balls[i].distance < 2 * balls[i].radius) {
					inContact = true;
				}
			}
			
			if(inContact) {
				numberOfBalls = 3;
				for(int i = 0; i < numberOfBalls; i++) {
					balls[i] = new Ball(Math.random(), Math.random(), Math.random() * (lowestVelocity) + lowestVelocity, Math.random() * (lowestVelocity) + lowestVelocity, 0.025);
					score = 0;
					startTime = System.currentTimeMillis();
					changeInTime = System.currentTimeMillis();
					player.xPosition = 0.5;
					player.yPosition = 0.5;
				}
				
				
			}
			
			long currentTime = System.currentTimeMillis();
			if(currentTime > startTime + 1000) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				startTime = currentTime;
			}
			
			if(currentTime > changeInTime + 10000) {
				numberOfBalls++;
				double[] ballXnew = new double[numberOfBalls];
				double[] ballYnew = new double[numberOfBalls];
				double[] ballXVnew = new double[numberOfBalls];
				double[] ballYVnew = new double[numberOfBalls];
				for(int i = 0; i < numberOfBalls - 1; i++) {
					ballXnew[i] = balls[i].xPosition;
					ballYnew[i] = balls[i].yPosition;
					ballXVnew[i] = balls[i].xVelocity;
					ballYVnew[i] = balls[i].yVelocity;
				}
				ballXnew[numberOfBalls-1] = Math.random();
				ballYnew[numberOfBalls-1] = Math.random();
				ballXVnew[numberOfBalls-1] = Math.random() * (lowestVelocity) + lowestVelocity;
				ballYVnew[numberOfBalls-1] = Math.random() * (lowestVelocity) + lowestVelocity;
				balls[numberOfBalls-1].xPosition = ballXnew[numberOfBalls-1];
				balls[numberOfBalls-1].yPosition = ballYnew[numberOfBalls-1];
				balls[numberOfBalls-1].xVelocity = ballXVnew[numberOfBalls-1];
				balls[numberOfBalls-1].yVelocity = ballYVnew[numberOfBalls-1];
				changeInTime = currentTime;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < numberOfBalls; i++) {
				StdDraw.filledCircle(balls[i].xPosition, balls[i].yPosition, balls[i].radius);
			}
			
			player.draw();
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
