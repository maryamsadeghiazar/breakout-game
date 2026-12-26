package core;

public class BasicBrick extends Brick {

    public BasicBrick(int x, int y, int row, int col) {
        super(x, y, row, col, 1);
    }

    @Override
    public int getBaseScore() {
        return Constants.BRICK_POINTS;
    }
}