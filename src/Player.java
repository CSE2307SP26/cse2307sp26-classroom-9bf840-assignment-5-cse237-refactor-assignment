import edu.princeton.cs.introcs.StdDraw;

public class Player {

    private Player[] blackBall;

    public draw(int positionX, int positionY, int positionS) {
        if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				positionY = positionY + positionS;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				positionY = positionY - positionS;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				positionX = positionX - positionS;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				positionX = positionX + positionS;
			}
    }
}






