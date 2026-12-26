package core;

public class MultiHitBrick extends Brick {

    public MultiHitBrick(int x, int y, int row, int col, int hp) {
        super(x, y, row, col, hp);
    }

    @Override
    public int getBaseScore() {
        return Constants.BRICK_POINTS * getInitialHp();
    }
}