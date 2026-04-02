import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class RedBall {

    private double min_Velocity;
    private double max_Velocity;
    private int balls;
    private double radius;
    private double[] balls_X_Coordinate_Table;
    private double[] balls_Y_Coordinate_Table;
    private double[] bxv;
    private double[] bYv;

    public RedBall() {

        min_Velocity = 0.005;
        max_Velocity = 0.01;
        balls = 3;
        radius = 0.025;
        balls_X_Coordinate_Table = new double[balls];
        balls_Y_Coordinate_Table = new double[balls];
        bxv = new double[balls];
        bYv = new double[balls];
        
    }

    

    private  boolean check_Out_Of_Bounds(int balls, double radius, double player_Starting_X_Coordinate,
            double player_Starting_Y_Coordinate, double[] balls_X_Coordinate_Table, double[] balls_Y_Coordinate_Table,
            double[] bxv, double[] bYv) {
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

    private  void initialize_Velocities(double max_Velocity, int balls, double[] balls_X_Coordinate_Table,
            double[] balls_Y_Coordinate_Table, double[] bxv, double[] bYv) {
        for(int i = 0; i < balls; i++) {
            balls_X_Coordinate_Table[i] = Math.random();
            balls_Y_Coordinate_Table[i] = Math.random();
            bxv[i] = Math.random() * (max_Velocity - max_Velocity) + max_Velocity;
            bYv[i] = Math.random() * (max_Velocity - max_Velocity) + max_Velocity;
        }
    }


    public void updatePositions()
    {
        long now = System.currentTimeMillis();
        long st = System.currentTimeMillis();
        long dt = System.currentTimeMillis();
        if(now > dt + 10000) {
                balls++;
                double[] ballXnew = new double[balls];
                double[] ballYnew = new double[balls];
                double[] ballXVnew = new double[balls];
                double[] ballYVnew = new double[balls];
                for(int i = 0; i < balls - 1; i++) {
                    ballXnew[i] = balls_X_Coordinate_Table[i];
                    ballYnew[i] = balls_Y_Coordinate_Table[i];
                    ballXVnew[i] = bxv[i];
                    ballYVnew[i] = bYv[i];
                }
                ballXnew[balls-1] = Math.random();
                ballYnew[balls-1] = Math.random();
                ballXVnew[balls-1] = Math.random() * (max_Velocity - max_Velocity) + max_Velocity;
                ballYVnew[balls-1] = Math.random() * (max_Velocity - max_Velocity) + max_Velocity;
                balls_X_Coordinate_Table = ballXnew;
                balls_Y_Coordinate_Table = ballYnew;
                bxv = ballXVnew;
                bYv = ballYVnew;
                dt = now;
            }
    }

    public void colorRedBalls(){
        StdDraw.setPenColor(Color.red);
            for(int i = 0; i < balls; i++) {
                StdDraw.filledCircle(balls_X_Coordinate_Table[i], balls_Y_Coordinate_Table[i], radius);
            }
    }
}