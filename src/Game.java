import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import edu.princeton.cs.introcs.StdDraw;

public class Game {

	private final double arenaMin = 0.0;
	private final double arenaMax = 1.0;
	private final double ballRadius = 0.025;
	private final double playerStartX = 0.5;
	private final double playerStartY = 0.5;
	private final double playerSpeed = 0.01;
	private final double minBallSpeed = 0.005;
	private final double maxBallSpeed = 0.01;
	private final int initialBallCount = 3;
	private final long scoreTickMillis = 1000;
	private final long addBallTickMillis = 10000;

	private final List<Ball> enemyBalls = new ArrayList<>();
	private final Player player = new Player(playerStartX, playerStartY);

	private int score = 0;
	private int highScore = 0;
	private long lastScoreUpdateTime = System.currentTimeMillis();
	private long lastBallAddTime = System.currentTimeMillis();

	public static void main(String[] args) {
		new Game().run();
	}

	private Game() {
		initializeBalls();
	}

	private void run() {
		StdDraw.enableDoubleBuffering();
		while (true) {
			updateGameState();
			drawFrame();
			StdDraw.show();
			StdDraw.pause(10);
		}
	}

	private void updateGameState() {
		handlePlayerInput();
		clampPlayerToArena();
		updateEnemyBalls();

		if (playerWasHit()) {
			resetRound();
		}

		long now = System.currentTimeMillis();
		updateScore(now);
		addBallOverTime(now);
	}

	private void handlePlayerInput() {
		if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
			player.moveBy(0, playerSpeed);
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
			player.moveBy(0, -playerSpeed);
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
			player.moveBy(-playerSpeed, 0);
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
			player.moveBy(playerSpeed, 0);
		}
	}

	private void clampPlayerToArena() {
		player.clampToArena(arenaMin, arenaMax);
	}

	private void updateEnemyBalls() {
		for (Ball ball : enemyBalls) {
			ball.move();
			ball.bounceOffWalls(arenaMin, arenaMax, ballRadius);
		}
		handleBallCollisions();
	}

	private void handleBallCollisions() {
		for (int firstIndex = 0; firstIndex < enemyBalls.size(); firstIndex++) {
			for (int secondIndex = firstIndex + 1; secondIndex < enemyBalls.size(); secondIndex++) {
				Ball firstBall = enemyBalls.get(firstIndex);
				Ball secondBall = enemyBalls.get(secondIndex);
				if (firstBall.isTouching(secondBall.getX(), secondBall.getY(), 2 * ballRadius)) {
					firstBall.reverseVelocity();
					secondBall.reverseVelocity();
				}
			}
		}
	}

	private boolean playerWasHit() {
		for (Ball ball : enemyBalls) {
			if (ball.isTouching(player.getX(), player.getY(), 2 * ballRadius)) {
				return true;
			}
		}
		return false;
	}

	private void resetRound() {
		score = 0;
		player.resetPosition(playerStartX, playerStartY);
		lastScoreUpdateTime = System.currentTimeMillis();
		lastBallAddTime = lastScoreUpdateTime;
		initializeBalls();
	}

	private void initializeBalls() {
		enemyBalls.clear();
		for (int count = 0; count < initialBallCount; count++) {
			enemyBalls.add(createRandomBall());
		}
	}

	private Ball createRandomBall() {
		double randomX = Math.random();
		double randomY = Math.random();
		double randomXVelocity = randomSpeed();
		double randomYVelocity = randomSpeed();
		return new Ball(randomX, randomY, randomXVelocity, randomYVelocity);
	}

	private double randomSpeed() {
		double speed = Math.random() * (maxBallSpeed - minBallSpeed) + minBallSpeed;
		return Math.random() < 0.5 ? speed : -speed;
	}

	private void updateScore(long now) {
		if (now > lastScoreUpdateTime + scoreTickMillis) {
			score++;
			highScore = Math.max(highScore, score);
			lastScoreUpdateTime = now;
		}
	}

	private void addBallOverTime(long now) {
		if (now > lastBallAddTime + addBallTickMillis) {
			enemyBalls.add(createRandomBall());
			lastBallAddTime = now;
		}
	}

	private void drawFrame() {
		StdDraw.clear();
		drawEnemyBalls();
		drawPlayer();
		drawScoreboard();
	}

	private void drawEnemyBalls() {
		StdDraw.setPenColor(Color.RED);
		for (Ball ball : enemyBalls) {
			StdDraw.filledCircle(ball.getX(), ball.getY(), ballRadius);
		}
	}

	private void drawPlayer() {
		StdDraw.setPenColor(Color.BLACK);
		StdDraw.filledCircle(player.getX(), player.getY(), ballRadius);
	}

	private void drawScoreboard() {
		StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
	}

}
