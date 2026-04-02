import java.util.ArrayList;

public class BallManager {
    private ArrayList<Ball> balls;
    private long lastAddTime;
    private static final long ADD_INTERVAL = 10000;
    
    public BallManager() {
        balls = new ArrayList<>();
        lastAddTime = System.currentTimeMillis();
        
        for (int i = 0; i < 3; i++) {
            addBall();
        }
    }
    
    public void addBall() {
        balls.add(new Ball());
    }
    
    public void update() {
        // Update positions first
        for (Ball ball : balls) {
            ball.updatePosition();
        }
        
        // Then handle wall collisions
        for (Ball ball : balls) {
            ball.handleWallCollision();
        }
        
        // Then handle ball-to-ball collisions (matching original order)
        for (int i = 0; i < balls.size(); i++) {
            for (int j = 0; j < balls.size(); j++) {
                if (i != j) {
                    balls.get(i).handleBallCollision(balls.get(j));
                }
            }
        }
    }
    
    public void addBallIfNeeded() {
        long currentTime = System.currentTimeMillis();
        
        if (currentTime > lastAddTime + ADD_INTERVAL) {
            addBall();
            lastAddTime = currentTime;
        }
    }
    
    public boolean checkPlayerCollision(Player player) {
        for (Ball ball : balls) {
            if (ball.collidesWith(player)) {
                return true;
            }
        }
        return false;
    }
    
    public void reset() {
        balls.clear();
        for (int i = 0; i < 3; i++) {
            addBall();
        }
        lastAddTime = System.currentTimeMillis();
    }
    
    public void draw() {
        for (Ball ball : balls) {
            ball.draw();
        }
    }
    
    public int getBallCount() { return balls.size(); }
}