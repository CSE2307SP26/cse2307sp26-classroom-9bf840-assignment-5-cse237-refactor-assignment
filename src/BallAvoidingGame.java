import java.awt.Color;
import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class BallAvoidingGame {
	static final double LOWER_BALL_VELOCITY = 0.005;
	static final double UPPER_BALL_VELOCITY = 0.01;
	static final double BALL_RADIUS = 0.025;
	static final double PLAYER_SPEED = 0.01;

	int ballCount = 3;
	int currentScore = 0;
	int highScore = 0;
	double playerX = 0.5;
	double playerY = 0.5;

	double[] ballXPositions;
	double[] ballYPositions;
	double[] ballXVelocities;
	double[] ballYVelocities;

	long scoreTimer;
	long addBallTimer;

	private void initializeBalls() {
      for (int i = 0; i < ballCount; i++) {
        ballXPositions[i] = Math.random();
        ballYPositions[i] = Math.random();
        ballXVelocities[i] = Math.random() * (UPPER_BALL_VELOCITY - LOWER_BALL_VELOCITY) + LOWER_BALL_VELOCITY;
        ballYVelocities[i] = Math.random() * (UPPER_BALL_VELOCITY - LOWER_BALL_VELOCITY) + LOWER_BALL_VELOCITY;
        }
    }

	public void startGame() {
		ballXPositions = new double[ballCount];
		ballYPositions = new double[ballCount];
		ballXVelocities = new double[ballCount];
		ballYVelocities = new double[ballCount];

		initializeBalls();

		StdDraw.enableDoubleBuffering();

		scoreTimer = System.currentTimeMillis();
		addBallTimer = System.currentTimeMillis();

		while (true) {
			StdDraw.clear();
			boolean collided = false;

			for(int i = 0; i < ballCount; i++) {
				ballXPositions[i] += ballXVelocities[i];
				ballYPositions[i] += ballYVelocities[i];

				if(ballXPositions[i] + BALL_RADIUS > 1 || ballXPositions[i] - BALL_RADIUS < 0) { 
					ballXVelocities[i] = -ballXVelocities[i];
				}
				if(ballYPositions[i] + BALL_RADIUS > 1 || ballYPositions[i] - BALL_RADIUS < 0) { 
					ballYVelocities[i] = -ballYVelocities[i];
				}

				for(int j = 0; j < ballCount; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(ballXPositions[i] - ballXPositions[j], 2)
								           + Math.pow(ballYPositions[i] - ballYPositions[j], 2));
						if(d < 2 * BALL_RADIUS) {
							ballXVelocities[i] = -ballXVelocities[i];
							ballYVelocities[i] = -ballYVelocities[i];
						}
					}
				}

				double d = Math.sqrt(Math.pow(ballXPositions[i] - playerX, 2)
						           + Math.pow(ballYPositions[i] - playerY, 2));
				if(d < 2 * BALL_RADIUS) {
					collided = true;
				}
			}

			if(collided) {
				ballCount = 3;
				ballXPositions = new double[ballCount];
				ballYPositions = new double[ballCount];
				ballXVelocities = new double[ballCount];
				ballYVelocities = new double[ballCount];

				initializeBalls();

				currentScore = 0;
				scoreTimer = System.currentTimeMillis();
				addBallTimer = System.currentTimeMillis();
				playerX = 0.5;
				playerY = 0.5;
			}

			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				playerY += PLAYER_SPEED;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				playerY -= PLAYER_SPEED;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				playerX -= PLAYER_SPEED;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				playerX += PLAYER_SPEED;
			}

			if(playerX > 1) playerX = 1;
			if(playerX < 0) playerX = 0;
			if(playerY > 1) playerY = 1;
			if(playerY < 0) playerY = 0;

			long now = System.currentTimeMillis();
			if(now > scoreTimer + 1000) {
				currentScore++;
				if(currentScore > highScore) {
					highScore = currentScore;
				}
				scoreTimer = now;
			}

			if(now > addBallTimer + 10000) {
				ballCount++;
				double[] ballXnew = new double[ballCount];
				double[] ballYnew = new double[ballCount];
				double[] ballXVnew = new double[ballCount];
				double[] ballYVnew = new double[ballCount];

				for(int i = 0; i < ballCount - 1; i++) {
					ballXnew[i] = ballXPositions[i];
					ballYnew[i] = ballYPositions[i];
					ballXVnew[i] = ballXVelocities[i];
					ballYVnew[i] = ballYVelocities[i];
				}

				ballXnew[ballCount - 1] = Math.random();
				ballYnew[ballCount - 1] = Math.random();
				ballXVnew[ballCount - 1] = Math.random() * (UPPER_BALL_VELOCITY - LOWER_BALL_VELOCITY) + LOWER_BALL_VELOCITY;
				ballYVnew[ballCount - 1] = Math.random() * (UPPER_BALL_VELOCITY - LOWER_BALL_VELOCITY) + LOWER_BALL_VELOCITY;

				ballXPositions = ballXnew;
				ballYPositions = ballYnew;
				ballXVelocities = ballXVnew;
				ballYVelocities = ballYVnew;

				addBallTimer = now;
			}

			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < ballCount; i++) {
				StdDraw.filledCircle(ballXPositions[i], ballYPositions[i], BALL_RADIUS);
			}

			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerX, playerY, BALL_RADIUS);
			StdDraw.text(0.5, 0.1, "Score: " + currentScore + " High Score: " + highScore);

			StdDraw.show();
			StdDraw.pause(10);
		}
	}

	public static void main(String[] args) {
		BallAvoidingGame game = new BallAvoidingGame();
		game.startGame();
	}
}