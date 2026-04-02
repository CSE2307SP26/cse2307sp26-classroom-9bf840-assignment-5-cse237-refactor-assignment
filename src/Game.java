import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	private static final double MIN_VELOCITY = 0.005;
	private static final double MAX_VELOCITY = 0.01;
	private static final int INITIAL_BALL_COUNT = 3;
	private static final double RADIUS = 0.025;
	private static final double PLAYER_START_X = 0.5;
	private static final double PLAYER_START_Y = 0.5;
	private static final double PLAYER_SPEED = 0.01;
	private static final long SCORE_INTERVAL_MS = 1000;
	private static final long DIFFICULTY_INTERVAL_MS = 10000;
	private static final int FRAME_DELAY_MS = 10;

	private static int ballCount = INITIAL_BALL_COUNT;
	private static int score = 0;
	private static int highScore = 0;
	private static double playerX = PLAYER_START_X;
	private static double playerY = PLAYER_START_Y;
	private static double[] ballX = new double[INITIAL_BALL_COUNT];
	private static double[] ballY = new double[INITIAL_BALL_COUNT];
	private static double[] ballVelocityX = new double[INITIAL_BALL_COUNT];
	private static double[] ballVelocityY = new double[INITIAL_BALL_COUNT];
	private static long scoreTimer = System.currentTimeMillis();
	private static long difficultyTimer = System.currentTimeMillis();

	public static void main(String[] args) {
		resetGame();
		StdDraw.enableDoubleBuffering();
		runGameLoop();
	}

	private static void runGameLoop() {
		while (true) {
			StdDraw.clear();
			updateBallPositions();
			if (playerCollidedWithBall()) {
				resetGame();
			}
			handlePlayerMovement();
			keepPlayerInBounds();
			updateScore();
			addBallWhenNeeded();
			drawGame();
			StdDraw.show();
			StdDraw.pause(FRAME_DELAY_MS);
		}
	}

	private static void resetGame() {
		ballCount = INITIAL_BALL_COUNT;
		ballX = new double[INITIAL_BALL_COUNT];
		ballY = new double[INITIAL_BALL_COUNT];
		ballVelocityX = new double[INITIAL_BALL_COUNT];
		ballVelocityY = new double[INITIAL_BALL_COUNT];
		score = 0;
		playerX = PLAYER_START_X;
		playerY = PLAYER_START_Y;
		scoreTimer = System.currentTimeMillis();
		difficultyTimer = scoreTimer;
		initializeBalls(0, ballCount);
	}

	private static void initializeBalls(int startIndex, int endIndex) {
		for (int i = startIndex; i < endIndex; i++) {
			ballX[i] = Math.random();
			ballY[i] = Math.random();
			ballVelocityX[i] = randomVelocity();
			ballVelocityY[i] = randomVelocity();
		}
	}

	private static double randomVelocity() {
		return Math.random() * (MAX_VELOCITY - MIN_VELOCITY) + MIN_VELOCITY;
	}

	private static void updateBallPositions() {
		for (int i = 0; i < ballCount; i++) {
			ballX[i] += ballVelocityX[i];
			ballY[i] += ballVelocityY[i];
			bounceBallOffWalls(i);
			handleBallCollisions(i);
		}
	}

	private static void bounceBallOffWalls(int ballIndex) {
		if (ballX[ballIndex] + RADIUS > 1 || ballX[ballIndex] - RADIUS < 0) {
			ballVelocityX[ballIndex] = -ballVelocityX[ballIndex];
		}
		if (ballY[ballIndex] + RADIUS > 1 || ballY[ballIndex] - RADIUS < 0) {
			ballVelocityY[ballIndex] = -ballVelocityY[ballIndex];
		}
	}

	private static void handleBallCollisions(int currentBallIndex) {
		for (int otherBallIndex = 0; otherBallIndex < ballCount; otherBallIndex++) {
			if (currentBallIndex == otherBallIndex) {
				continue;
			}

			double distance = calculateDistance(
				ballX[currentBallIndex],
				ballY[currentBallIndex],
				ballX[otherBallIndex],
				ballY[otherBallIndex]
			);

			if (distance < 2 * RADIUS) {
				ballVelocityX[currentBallIndex] = -ballVelocityX[currentBallIndex];
				ballVelocityY[currentBallIndex] = -ballVelocityY[currentBallIndex];
			}
		}
	}

	private static boolean playerCollidedWithBall() {
		for (int i = 0; i < ballCount; i++) {
			double distance = calculateDistance(ballX[i], ballY[i], playerX, playerY);
			if (distance < 2 * RADIUS) {
				return true;
			}
		}
		return false;
	}

	private static double calculateDistance(double x1, double y1, double x2, double y2) {
		return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
	}

	private static void handlePlayerMovement() {
		if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
			playerY += PLAYER_SPEED;
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
			playerY -= PLAYER_SPEED;
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
			playerX -= PLAYER_SPEED;
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
			playerX += PLAYER_SPEED;
		}
	}

	private static void keepPlayerInBounds() {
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
	}

	private static void updateScore() {
		long currentTime = System.currentTimeMillis();
		if (currentTime > scoreTimer + SCORE_INTERVAL_MS) {
			score++;
			if (score > highScore) {
				highScore = score;
			}
			scoreTimer = currentTime;
		}
	}

	private static void addBallWhenNeeded() {
		long currentTime = System.currentTimeMillis();
		if (currentTime <= difficultyTimer + DIFFICULTY_INTERVAL_MS) {
			return;
		}

		int previousBallCount = ballCount;
		ballCount++;
		expandBallArrays(previousBallCount);
		initializeBalls(previousBallCount, ballCount);
		difficultyTimer = currentTime;
	}

	private static void expandBallArrays(int previousBallCount) {
		double[] newBallX = new double[ballCount];
		double[] newBallY = new double[ballCount];
		double[] newBallVelocityX = new double[ballCount];
		double[] newBallVelocityY = new double[ballCount];

		for (int i = 0; i < previousBallCount; i++) {
			newBallX[i] = ballX[i];
			newBallY[i] = ballY[i];
			newBallVelocityX[i] = ballVelocityX[i];
			newBallVelocityY[i] = ballVelocityY[i];
		}

		ballX = newBallX;
		ballY = newBallY;
		ballVelocityX = newBallVelocityX;
		ballVelocityY = newBallVelocityY;
	}

	private static void drawGame() {
		StdDraw.setPenColor(Color.red);
		for (int i = 0; i < ballCount; i++) {
			StdDraw.filledCircle(ballX[i], ballY[i], RADIUS);
		}

		StdDraw.setPenColor(Color.black);
		StdDraw.filledCircle(playerX, playerY, RADIUS);
		StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
	}
}
