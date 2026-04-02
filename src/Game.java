import java.awt.Color;
import java.util.ArrayList;

import edu.princeton.cs.introcs.StdDraw;

public class Game {
    private static final double MIN_BALL_SPEED = 0.005;
    private static final double MAX_BALL_SPEED = 0.01;
    private static final int INITIAL_BALL_COUNT = 3;
    private static final double BALL_RADIUS = 0.025;
    private static final double PLAYER_SPEED = 0.01;
    private static final long SCORE_INTERVAL_MS = 1000;
    private static final long NEW_BALL_INTERVAL_MS = 10000;
    private static final int FRAME_DELAY_MS = 10;

    private ArrayList<Ball> balls;
    private Player player;
    private int score;
    private int highScore;
    private long lastScoreTime;
    private long lastNewBallTime;

    public Game() {
        player = new Player(0.5, 0.5, PLAYER_SPEED, BALL_RADIUS);
        balls = new ArrayList<>();
        score = 0;
        highScore = 0;
        initializeBalls();
        lastScoreTime = System.currentTimeMillis();
        lastNewBallTime = System.currentTimeMillis();
    }

    private void initializeBalls() {
        balls.clear();
        for (int i = 0; i < INITIAL_BALL_COUNT; i++) {
            balls.add(new Ball(BALL_RADIUS, MIN_BALL_SPEED, MAX_BALL_SPEED));
        }
    }

    private void resetGame() {
        score = 0;
        player.reset();
        initializeBalls();
        long now = System.currentTimeMillis();
        lastScoreTime = now;
        lastNewBallTime = now;
    }

    private void addNewBall() {
        balls.add(new Ball(BALL_RADIUS, MIN_BALL_SPEED, MAX_BALL_SPEED));
    }

    private void updateBalls() {
        for (Ball ball : balls) {
            ball.move();
            ball.bounceOffWalls();
        }
        handleBallCollisions();
    }

    private void handleBallCollisions() {
        for (int i = 0; i < balls.size(); i++) {
            for (int j = 0; j < balls.size(); j++) {
                if (i != j && balls.get(i).collidesWith(balls.get(j))) {
                    balls.get(i).reverseVelocity();
                }
            }
        }
    }

    private boolean playerCollidesWithAnyBall() {
        for (Ball ball : balls) {
            if (ball.collidesWithPlayer(player)) {
                return true;
            }
        }
        return false;
    }

    private void updateScore(long now) {
        if (now > lastScoreTime + SCORE_INTERVAL_MS) {
            score++;
            if (score > highScore) {
                highScore = score;
            }
            lastScoreTime = now;
        }
    }

    private void checkAddNewBall(long now) {
        if (now > lastNewBallTime + NEW_BALL_INTERVAL_MS) {
            addNewBall();
            lastNewBallTime = now;
        }
    }

    private void draw() {
        StdDraw.clear();
        for (Ball ball : balls) {
            ball.draw();
        }
        player.draw();
        StdDraw.setPenColor(Color.BLACK);
        StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
        StdDraw.show();
    }

    public void run() {
        StdDraw.enableDoubleBuffering();
        while (true) {
            updateBalls();

            if (playerCollidesWithAnyBall()) {
                resetGame();
            }

            player.handleInput();

            long now = System.currentTimeMillis();
            updateScore(now);
            checkAddNewBall(now);

            draw();
            StdDraw.pause(FRAME_DELAY_MS);
        }
    }

    public static void main(String[] args) {
        new Game().run();
    }
}
