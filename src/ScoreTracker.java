import edu.princeton.cs.introcs.StdDraw;

public class ScoreTracker {

    private static final long SCORE_INTERVAL_MS = 1000;
    private static final long SPAWN_INTERVAL_MS = 10000;

    private int score;
    private int highScore;
    private long lastScoreTime;
    private long lastSpawnTime;

    public ScoreTracker() {
        reset();
    }

    public void tick() {
        long now = System.currentTimeMillis();
        if (now > lastScoreTime + SCORE_INTERVAL_MS) {
            score++;
            if (score > highScore) highScore = score;
            lastScoreTime = now;
        }
    }

    public boolean shouldSpawnBall() {
        long now = System.currentTimeMillis();
        if (now > lastSpawnTime + SPAWN_INTERVAL_MS) {
            lastSpawnTime = now;
            return true;
        }
        return false;
    }

    public void reset() {
        score = 0;
        lastScoreTime = System.currentTimeMillis();
        lastSpawnTime = System.currentTimeMillis();
    }

    public void draw() {
        StdDraw.setPenColor(java.awt.Color.BLACK);
        StdDraw.text(0.5, 0.1, "Score: " + score + "  High Score: " + highScore);
    }
}