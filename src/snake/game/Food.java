package snake.game;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.Random;

/** 食物：随机生成在空格子上，且不与蛇身重叠。 */
public class Food implements Renderable {

    private final Random random = new Random();
    private Point position;

    public Point getPosition() {
        return position;
    }

    /** 在 (0,0)~(cols-1,rows-1) 内找一个蛇身之外的格子 */
    public void spawn(int cols, int rows, Snake snake) {
        Point candidate;
        int guard = 0;
        do {
            candidate = new Point(random.nextInt(cols), random.nextInt(rows));
            guard++;
        } while (snake.occupies(candidate) && guard < cols * rows * 2);
        this.position = candidate;
    }

    public boolean isAt(Point p) {
        return position != null && position.equals(p);
    }

    @Override
    public void render(GraphicsContext g, int cell) {
        if (position == null) return;
        g.setFill(Color.web("#ff7b72"));
        g.fillOval(position.getX() * cell + 3, position.getY() * cell + 3,
                   cell - 6, cell - 6);
    }
}
