public class PlayerBall extends Ball {

    private final boolean colorRed = true;

    public PlayerBall(double xPos, double yPos, double xPosInc, double yPosInc) {
        super(xPos, yPos, xPosInc, yPosInc);
    }

    public boolean getColorIsRed() {
        return colorRed;
    }


}
