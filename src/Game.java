import edu.princeton.cs.introcs.StdDraw;

public class Game {
	private static final double BALL_RADIUS = 0.025;
	private static final double PLAYER_SPEED = 0.01;
	private static final int INITIAL_BALL_COUNT = 3;
	private static final int SCORE_UPDATE_INTERVAL_MS = 1000;
	private static final int BALL_ADDITION_INTERVAL_MS = 10000;
	private static final int RENDER_DELAY_MS = 10;

	private Ball[] balls;
	private Player player;
	private int currentScore;
	private int highScore;
	private long scoreUpdateTime;
	private long ballAdditionTime;

	public Game() {
		player = new Player(BALL_RADIUS, PLAYER_SPEED);
		highScore = 0;
		initializeBalls();
		StdDraw.enableDoubleBuffering();
	}

	private void initializeBalls() {
		balls = new Ball[INITIAL_BALL_COUNT];
		for (int i = 0; i < INITIAL_BALL_COUNT; i++) {
			balls[i] = new Ball(BALL_RADIUS);
		}
	}

	public void run() {
		scoreUpdateTime = System.currentTimeMillis();
		ballAdditionTime = System.currentTimeMillis();

		while (true) {
			updateGame();
			render();
		}
	}

	private void updateGame() {
		StdDraw.clear();

		updateBalls();
		boolean hasCollision = checkForPlayerCollision();

		if (hasCollision) {
			resetGame();
		}

		player.handleInput();
		updateScore();
		attemptToAddBall();
	}

	private void updateBalls() {
		for (int i = 0; i < balls.length; i++) {
			balls[i].update();
			checkForBallCollisions(i);
		}
	}

	private void checkForBallCollisions(int ballIndex) {
		for (int i = 0; i < balls.length; i++) {
			if (ballIndex != i) {
				balls[ballIndex].handleCollisionWith(balls[i]);
			}
		}
	}

	private boolean checkForPlayerCollision() {
		for (Ball ball : balls) {
			double distance = player.getDistanceTo(ball);
			if (distance < 2 * ball.getRadius()) {
				return true;
			}
		}
		return false;
	}

	private void updateScore() {
		long currentTime = System.currentTimeMillis();
		if (currentTime > scoreUpdateTime + SCORE_UPDATE_INTERVAL_MS) {
			currentScore++;
			if (currentScore > highScore) {
				highScore = currentScore;
			}
			scoreUpdateTime = currentTime;
		}
	}

	private void attemptToAddBall() {
		long currentTime = System.currentTimeMillis();
		if (currentTime > ballAdditionTime + BALL_ADDITION_INTERVAL_MS) {
			addNewBall();
			ballAdditionTime = currentTime;
		}
	}

	private void addNewBall() {
		Ball[] expandedBalls = new Ball[balls.length + 1];
		for (int i = 0; i < balls.length; i++) {
			expandedBalls[i] = balls[i];
		}
		expandedBalls[balls.length] = new Ball(BALL_RADIUS);
		balls = expandedBalls;
	}

	private void resetGame() {
		int ballCount = INITIAL_BALL_COUNT;
		balls = new Ball[ballCount];
		for (int i = 0; i < ballCount; i++) {
			balls[i] = new Ball(BALL_RADIUS);
			currentScore = 0;
			scoreUpdateTime = System.currentTimeMillis();
			ballAdditionTime = System.currentTimeMillis();
			player.reset();
		}
	}

	private void render() {
		for (Ball ball : balls) {
			ball.draw();
		}
		player.draw();
		drawScoreDisplay();
		StdDraw.show();
		StdDraw.pause(RENDER_DELAY_MS);
	}

	private void drawScoreDisplay() {
		StdDraw.setPenColor(StdDraw.BLACK);
		String scoreText = "Score: " + currentScore + " High Score: " + highScore;
		StdDraw.text(0.5, 0.1, scoreText);
	}

	public static void main(String[] args) {
		Game game = new Game();
		game.run();
	}
}
