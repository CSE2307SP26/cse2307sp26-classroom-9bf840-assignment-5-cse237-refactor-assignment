import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	private static final double MINN_BALL_SPEED = 0.005;
    private static final double MAX_BALL_SPEED = 0.01;
    private static final double PLAYER_SPEED = 0.01;
    private static final double CIRCLE_RADIUS = 0.025;
    private static final int BALL_COUNT = 3;
    private static final int SCORE_UPDATE_INTERVAL_MS = 1000;
    private static final int NEW_BALL_INTERVAL_MS = 10000;

    private Ball[] balls;
    private Player player;
    private int score;
    private int highScore;
    private long lastScoreUpdateTime;
    private long lastBallAddedTime;

    public Game() {
        StdDraw.enableDoubleBuffering();
        resetGame();
    }

	public static void main(String[] args) {
		Game game = new Game();
        game.run();
    }
    
	public void run() {
        while (true) {
            updateGame();
            drawGame();
            StdDraw.pause(10);
        }
	
	}

	private void updateGame() {
        updateBalls();
        updatePlayer();

        if (playerWasHit()) {
            resetGame();
            return;
        }

        updateScore();
        addBallIfNeeded();
    }

    private void updateBalls() {
        moveBalls();
        handleBallCollisions();
    }

    private void updatePlayer() {
        handlePlayerInput();
        player.keepInBounds();
    }

	private void moveBalls() {
        for (Ball ball : balls) {
            ball.move();
            ball.bounceOffWalls();
        }
    }

    private void handleBallCollisions() {
        for (int firstBallIndex = 0; firstBallIndex < balls.length; firstBallIndex++) {
            for (int secondBallIndex = firstBallIndex + 1; secondBallIndex < balls.length; secondBallIndex++) {
                if (balls[firstBallIndex].isTouching(balls[secondBallIndex])) {
                    balls[firstBallIndex].reverseDirection();
                    balls[secondBallIndex].reverseDirection();
                }
            }
        }
    }

    private boolean playerWasHit() {
        for (Ball ball : balls) {
            if (ball.isTouching(player.getX(), player.getY())) {
                return true;
            }
        }

        return false;
    }

    private void handlePlayerInput() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
            player.moveUp();
        }

        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
            player.moveDown();
        }

        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
            player.moveLeft();
        }

        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
            player.moveRight();
        }
    }

    private void updateScore() {
        long currentTime = System.currentTimeMillis();

        if (currentTime - lastScoreUpdateTime >= SCORE_UPDATE_INTERVAL_MS) {
            score++;

            if (score > highScore) {
                highScore = score;
            }

            lastScoreUpdateTime = currentTime;
        }
    }

    private void addBallIfNeeded() {
        long currentTime = System.currentTimeMillis();

        if (currentTime - lastBallAddedTime >= NEW_BALL_INTERVAL_MS) {
            Ball[] updatedBalls = new Ball[balls.length + 1];

            for (int ballIndex = 0; ballIndex < balls.length; ballIndex++) {
                updatedBalls[ballIndex] = balls[ballIndex];
            }

            updatedBalls[updatedBalls.length - 1] = createRandomBall();
            balls = updatedBalls;
            lastBallAddedTime = currentTime;
        }
    }

    private void drawGame() {
        StdDraw.clear();
        StdDraw.setPenColor(Color.RED);

        for (Ball ball : balls) {
            ball.draw();
        }

        StdDraw.setPenColor(Color.BLACK);
        player.draw();
        StdDraw.text(0.5, 0.1, "Score: " + score + "   High Score: " + highScore);
        StdDraw.show();
    }

    private void resetGame() {
        balls = new Ball[BALL_COUNT];

        for (int ballIndex = 0; ballIndex < balls.length; ballIndex++) {
            balls[ballIndex] = createRandomBall();
        }

        player = new Player(0.5, 0.5, PLAYER_SPEED, CIRCLE_RADIUS);
        score = 0;
        lastScoreUpdateTime = System.currentTimeMillis();
        lastBallAddedTime = System.currentTimeMillis();
    }

    private Ball createRandomBall() {
        double xPosition = Math.random();
        double yPosition = Math.random();
        double xVelocity = randomSpeed();
        double yVelocity = randomSpeed();

        return new Ball(xPosition, yPosition, xVelocity, yVelocity, CIRCLE_RADIUS);
    }

    private double randomSpeed() {
        double speed = Math.random() * (MAX_BALL_SPEED - MINN_BALL_SPEED) + MINN_BALL_SPEED;

        if (Math.random() < 0.5) {
            speed = -speed;
        }

        return speed;
    }
}
