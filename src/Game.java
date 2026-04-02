import java.util.ArrayList;
import java.util.List;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	private static final double MIN_VELOCITY = 0.005;
	private static final double MAX_VELOCITY = 0.01;
	private static final double BALL_RADIUS = 0.025;
	private static final double PLAYER_SPEED = 0.01;
	private static final int INITIAL_BALL_COUNT = 3;
	private static final int SCORE_INTERVAL_MILLISECONDS = 1000;
	private static final int DIFFICULTY_INTERVAL_MILLISECONDS = 10000;
	private List<Ball> balls;
	private Player player;
	private int score;
	private int highScore;
	private long scoreTimer;
	private long difficultyTimer;

	public Game() {
		player = new Player(0.5, 0.5, PLAYER_SPEED, BALL_RADIUS);
		balls = new ArrayList<>();
		score = 0;
		highScore = 0;
		spawnBalls(INITIAL_BALL_COUNT);
		scoreTimer = System.currentTimeMillis();
		difficultyTimer = System.currentTimeMillis();
	}

	private void spawnBalls(int count) {
		for (int i = 0; i < count; i++) {
			balls.add(new Ball(BALL_RADIUS, MIN_VELOCITY, MAX_VELOCITY));
		}
	}

	public void run() {
		StdDraw.enableDoubleBuffering();

		while (true) {
			update();
			draw();
			StdDraw.show();
			StdDraw.pause(10);
		}
	}

	private void update() {
		player.handleInput();
		updateBalls();

		if (checkPlayerCollision()) {
			reset();
		}

		updateScore();
		updateDifficulty();
	}

	private void updateBalls() {
		for (int i = 0; i < balls.size(); i++) {
			Ball ball = balls.get(i);
			ball.move();
			ball.bounceOffWalls();

			for (int j = i + 1; j < balls.size(); j++) {
				Ball other = balls.get(j);
				if (ball.isCollidingWith(other)) {
					ball.reverseDirection();
					other.reverseDirection();
				}
			}
		}
	}

	private boolean checkPlayerCollision() {
		for (Ball ball : balls) {
			if (ball.isCollidingWith(player.getX(), player.getY())) {
				return true;
			}
		}
		return false;
	}

	private void reset() {
		balls.clear();
		spawnBalls(INITIAL_BALL_COUNT);
		player.resetToCenter();
		score = 0;
		scoreTimer = System.currentTimeMillis();
		difficultyTimer = System.currentTimeMillis();
	}

	private void updateScore() {
		long now = System.currentTimeMillis();
		if (now > scoreTimer + SCORE_INTERVAL_MILLISECONDS) {
			score++;
			if (score > highScore) {
				highScore = score;
			}
			scoreTimer = now;
		}
	}

	private void updateDifficulty() {
		long now = System.currentTimeMillis();
		if (now > difficultyTimer + DIFFICULTY_INTERVAL_MILLISECONDS) {
			spawnBalls(1);
			difficultyTimer = now;
		}
	}

	private void draw() {
		StdDraw.clear();
		for (Ball ball : balls) {
			ball.draw();
		}
		player.draw();
		StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
	}

	public static void main(String[] args) {
		Game game = new Game();
		game.run();
	}
}
