import java.awt.Color;
import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class Game {

    //i did not quite finish implementing all of the methods, but this main method would be what I would it would look like if all methods were implemented.

    public static void main(String[] args) {

        BlackBall player = new BlackBall();
        RedBall enemies = new RedBall();

        StdDraw.enableDoubleBuffering();

        while (true) {

            StdDraw.clear();

            player.keyPressed(null);

            enemies.updatePositions();

            enemies.colorRedBalls();
            player.colorBlackText();

            player.updateScore();

            StdDraw.show();
            StdDraw.pause(10);

}
    }
}