import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;


public class Game {
    // Minimum and maximum speed for each enemy ball
    private static final double MIN_BALL_SPEED = 0.005;
    private static final double MAX_BALL_SPEED = 0.01;
    private static final int INITIAL_BALL_COUNT = 3;
    // Radius used for both the player and the enemy balls
    private static final double RADIUS = 0.025;
    // Distance the player moves each frame
    private static final double PLAYER_SPEED = 0.01;
    // Time intervals used in the game
    private static final long SCORE_INTERVAL_MS = 1000;
    private static final long ADD_BALL_INTERVAL_MS = 10000;
	//private static final is a constant that is only used within this class, globally shared, and will never change.

    private static class BallData {
        double[] x;
        double[] y;
        double[] xVelocity;
        double[] yVelocity;

        BallData(int ballCount) {
            x = new double[ballCount];
            y = new double[ballCount];
            xVelocity = new double[ballCount];
            yVelocity = new double[ballCount];
        }
    }
    public static void main(String[] args) {
        int ballCount = INITIAL_BALL_COUNT;
        int score = 0;
        int highScore = 0;

        double playerX = 0.5;
        double playerY = 0.5;

        BallData balls = new BallData(ballCount);
		
		for(int i = 0; i < ballCount; i++) {
    		balls.x[i] = Math.random();
    		balls.y[i] = Math.random();
    		balls.xVelocity[i] = Math.random() * (MAX_BALL_SPEED - MIN_BALL_SPEED) + MIN_BALL_SPEED;
    		balls.yVelocity[i] = Math.random() * (MAX_BALL_SPEED - MIN_BALL_SPEED) + MIN_BALL_SPEED;
		}	
		
		StdDraw.enableDoubleBuffering();
		
		long lastScoreTime = System.currentTimeMillis();
        long lastBallAddedTime = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean collision = false;
			for(int i = 0; i < ballCount; i++) {
				balls.x[i] = balls.x[i] + balls.xVelocity[i];
				balls.y[i] = balls.y[i] + balls.yVelocity[i];


				if(balls.x[i] + RADIUS > 1 || balls.x[i] - RADIUS < 0) { 
					balls.xVelocity[i] = -balls.xVelocity[i];
				}

				
				if(balls.y[i] + RADIUS > 1 || balls.y[i] - RADIUS < 0) { 
					balls.yVelocity[i] = -balls.yVelocity[i];
				}


				for(int j = 0; j < ballCount; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(balls.x[i] - balls.x[j], 2) + Math.pow(balls.y[i] - balls.y[j], 2));
						if(d < 2 * RADIUS) {
							balls.xVelocity[i] = -balls.xVelocity[i];
							balls.yVelocity[i] = -balls.yVelocity[i];
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(balls.x[i] - playerX, 2) + Math.pow(balls.y[i] - playerY, 2));
				if(d < 2 * RADIUS) {
					collision = true;
				}
			}
			
			if(collision) {
				ballCount = INITIAL_BALL_COUNT;
				balls = resetGame(ballCount);
				score = 0;
				playerX = 0.5;
				playerY = 0.5;
				lastScoreTime = System.currentTimeMillis();
                lastBallAddedTime = System.currentTimeMillis();	
			}


			
            if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
                playerY = playerY + PLAYER_SPEED;
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
                playerY = playerY - PLAYER_SPEED;
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
                playerX = playerX - PLAYER_SPEED;
            }
            if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
                playerX = playerX + PLAYER_SPEED;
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

			if(currentTime > lastScoreTime + SCORE_INTERVAL_MS) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				lastScoreTime = currentTime;
			}
			
			if(currentTime > lastBallAddedTime + ADD_BALL_INTERVAL_MS) {
				ballCount++;
				BallData largerBallData = new BallData(ballCount);

                copyBallData(balls, largerBallData, ballCount - 1);

				largerBallData.x[ballCount - 1] = Math.random();
				largerBallData.y[ballCount - 1] = Math.random();
				largerBallData.xVelocity[ballCount - 1] = Math.random() * (MAX_BALL_SPEED - MIN_BALL_SPEED) + MIN_BALL_SPEED;
				largerBallData.yVelocity[ballCount - 1] = Math.random() * (MAX_BALL_SPEED - MIN_BALL_SPEED) + MIN_BALL_SPEED;
				balls = largerBallData;
				lastBallAddedTime = currentTime;
			}
			drawGame(balls, ballCount, playerX, playerY, score, highScore);		
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
	//Three Methods I made
	// Reset the game by creating a new BallData object and filling it with fresh random positions and velocities.
	
    private static BallData resetGame(int ballCount) {
        BallData balls = new BallData(ballCount);

        for (int i = 0; i < ballCount; i++) {
            balls.x[i] = Math.random();
            balls.y[i] = Math.random();
            balls.xVelocity[i] = Math.random() * (MAX_BALL_SPEED - MIN_BALL_SPEED) + MIN_BALL_SPEED;
            balls.yVelocity[i] = Math.random() * (MAX_BALL_SPEED - MIN_BALL_SPEED) + MIN_BALL_SPEED;
        }

        return balls;
    }

	// Copy old ball data into a larger BallData object when the game adds one more ball.
    
    private static void copyBallData(BallData oldBalls, BallData newBalls, int oldBallCount) {
        for (int i = 0; i < oldBallCount; i++) {
            newBalls.x[i] = oldBalls.x[i];
            newBalls.y[i] = oldBalls.y[i];
            newBalls.xVelocity[i] = oldBalls.xVelocity[i];
            newBalls.yVelocity[i] = oldBalls.yVelocity[i];
        }
    }

	// Draw all balls, the player, and the score text.

    private static void drawGame(BallData balls, int ballCount,
                                 double playerX, double playerY,
                                 int score, int highScore) {
        StdDraw.setPenColor(Color.RED);
        for (int i = 0; i < ballCount; i++) {
            StdDraw.filledCircle(balls.x[i], balls.y[i], RADIUS);
        }

        StdDraw.setPenColor(Color.BLACK);
        StdDraw.filledCircle(playerX, playerY, RADIUS);
        StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
    }
}
