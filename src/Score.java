import edu.princeton.cs.introcs.StdDraw;

public class Score {
    private int currentScore;
    private int highScore;
    private long lastUpdateTime;
    private static final long UPDATE_INTERVAL = 1000;
    
    public Score() {
        currentScore = 0;
        highScore = 0;
        lastUpdateTime = System.currentTimeMillis();
    }
    
    public void update() {
        long currentTime = System.currentTimeMillis();
        
        if (currentTime > lastUpdateTime + UPDATE_INTERVAL) {
            currentScore++;
            highScore = Math.max(currentScore, highScore);
            lastUpdateTime = currentTime;
        }
    }
    
    public void reset() {
        currentScore = 0;
        lastUpdateTime = System.currentTimeMillis();
    }
    
    public void draw() {
        StdDraw.text(0.5, 0.1, "Score: " + currentScore + " High Score: " + highScore);
    }
    
    public int getCurrentScore() { return currentScore; }
    public int getHighScore() { return highScore; }
}