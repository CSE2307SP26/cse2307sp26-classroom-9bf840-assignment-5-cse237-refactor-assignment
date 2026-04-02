import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class BlackBall {

    //some of these may not be needed
    private int balls = 3;
    private double radius = 0.025;
    private int score = 0;
    private int highScore = 0;
    private double player_Starting_X_Coordinate = 0.5;
    private double player_Starting_Y_Coordinate = 0.5;
    private double player_Velocity = 0.01;
    private double[] balls_X_Coordinate_Table = new double[balls];
    private double[] balls_Y_Coordinate_Table = new double[balls];
    private double[] bxv = new double[balls];
    private double[] bYv = new double[balls];

    public BlackBall() {

        
        balls = 3;
        radius = 0.025;
        balls_X_Coordinate_Table = new double[balls];
        balls_Y_Coordinate_Table = new double[balls];
        bxv = new double[balls];
        bYv = new double[balls];
        
    }
    

    public boolean check_Out_Of_Bounds(int balls, double radius, double player_Starting_X_Coordinate,
            double player_Starting_Y_Coordinate, double[] balls_X_Coordinate_Table, double[] balls_Y_Coordinate_Table,
            double[] bxv, double[] bYv) { //i realize there are too many params here, but i did not have time to distill it more. ideally less than 4
        boolean c = false;
        for(int i = 0; i < balls; i++) {
            
        
            balls_X_Coordinate_Table[i] = balls_X_Coordinate_Table[i] + bxv[i];
            balls_Y_Coordinate_Table[i] = balls_Y_Coordinate_Table[i] + bYv[i];
            if(balls_X_Coordinate_Table[i] + radius > 1 || balls_X_Coordinate_Table[i] - radius < 0) { 
                bxv[i] = -bxv[i];
            }
            if(balls_Y_Coordinate_Table[i] + radius > 1 || balls_Y_Coordinate_Table[i] - radius < 0) { 
                bYv[i] = -bYv[i];
            }
            for(int j = 0; j < balls; j++) {
                if(i != j) {
                    double d = Math.sqrt(Math.pow(balls_X_Coordinate_Table[i] - balls_X_Coordinate_Table[j], 2) + Math.pow(balls_Y_Coordinate_Table[i] - balls_Y_Coordinate_Table[j], 2));
                    if(d < 2 * radius) {
                        bxv[i] = -bxv[i];
                        bYv[i] = -bYv[i];
                    }
                }
            }
            
            double d = Math.sqrt(Math.pow(balls_X_Coordinate_Table[i] - player_Starting_X_Coordinate, 2) + Math.pow(balls_Y_Coordinate_Table[i] - player_Starting_Y_Coordinate, 2));
            if(d < 2 * radius) {
                c = true;
            }
        }
        return c;
    }

    

    public void keyPressed(KeyEvent e) {
        if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
                player_Starting_Y_Coordinate = player_Starting_Y_Coordinate + player_Velocity;
            }
            if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
                player_Starting_Y_Coordinate = player_Starting_Y_Coordinate - player_Velocity;
            }
            if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
                player_Starting_X_Coordinate = player_Starting_X_Coordinate - player_Velocity;
            }
            if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
                player_Starting_X_Coordinate = player_Starting_X_Coordinate + player_Velocity;
            }
    }

    public void updateScore(){
        long st = System.currentTimeMillis();
        long now = System.currentTimeMillis();
            if(now > st + 1000) {
                score++;
                if(score > highScore) {
                    highScore = score;
                }
                st = now;
            }
    }

    public void colorBlackText(){
        StdDraw.setPenColor(Color.black);
            StdDraw.filledCircle(player_Starting_X_Coordinate, player_Starting_Y_Coordinate, radius);
            StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
    }
}

