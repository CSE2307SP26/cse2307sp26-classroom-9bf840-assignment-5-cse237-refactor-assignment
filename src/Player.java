import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Player {
    public double x = 0.5;
    public double y = 0.5;
    public final double speed = 0.01;

    public void handleInput(){
        if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
			y = y + speed;
		}
		if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
			y = y - speed;
		}
		if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
			x = x - speed;
		}
		if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
			x = x + speed;
		}
    }

    public void keepOnScreen(){
        if (x>1){
            x = 1;
        }
        if (x<0){
            x = 0;
        }
        if (y>1){
            y = 1;
        }
        if (y<0){
            y = 0;
        }
    }

}
