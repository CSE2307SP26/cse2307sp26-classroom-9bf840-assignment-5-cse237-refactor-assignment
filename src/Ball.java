import java.awt.Color;

import edu.princeton.cs.introcs.StdDraw;

public class Ball {

    double x;
    double y;
    double xVel;
    double yVel;

    public Ball(double lv, double uv) {
        this.x = Math.random();
        this.y = Math.random();
        this.xVel = Math.random() * (uv - lv) + lv;
        this.yVel = Math.random() * (uv - lv) + lv;
    }
}
