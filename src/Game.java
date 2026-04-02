import java.util.ArrayList;
import java.util.List;
import edu.princeton.cs.introcs.StdDraw;

public class Game {

    private static final int INITIAL_BALL_NUMBER = 3;

    private List<Ball> balls = new ArrayList<>();
    private Player player = new Player();
    private ScoreTracker scoreTracker = new ScoreTracker();

    public static void main(String[] args) {
        new Game().run();
    }

    private void run() {
        StdDraw.enableDoubleBuffering();
        spawnInitialBalls();

        while (true) {
            StdDraw.clear();
            player.handleInput();
            updateBalls();
            scoreTracker.tick();
            if (scoreTracker.shouldSpawnBall()) balls.add(new Ball());
            drawAll();
            StdDraw.show();
            StdDraw.pause(10);
        }
    }

    private void spawnInitialBalls() {
        balls.clear();
        for (int i = 0; i < INITIAL_BALL_NUMBER; i++) {
            balls.add(new Ball());
        }
    }

    private void updateBalls() {
        for (Ball ball : balls) ball.update();
        resolveBallCollisions();
        if (isPlayerHit()) resetGame();
    }

    private void resolveBallCollisions() {
        for (int i = 0; i < balls.size(); i++)
            for (int j = 0; j < balls.size(); j++)
                if (i != j) balls.get(i).resolveCollisionWith(balls.get(j));
    }

    private boolean isPlayerHit() {
        for (Ball ball : balls)
            if (ball.isCollidingWith(player)) return true;
        return false;
    }

    private void resetGame() {
        player.reset();
        scoreTracker.reset();
        spawnInitialBalls();
    }

    private void drawAll() {
        for (Ball ball : balls) ball.draw();
        player.draw();
        scoreTracker.draw();
    }
}