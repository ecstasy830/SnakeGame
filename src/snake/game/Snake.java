package snake.game;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 蛇：用 ArrayList（集合框架知识点）保存蛇身，下标 0 是蛇头。
 * 只负责自身状态与碰撞判定，不依赖任何 JavaFX 控件。
 */
public class Snake implements Renderable {

    private final ArrayList<Point> body;
    private Direction direction;

    /** 初始三节，朝右 */
    public Snake(int startX, int startY) {
        this.body = new ArrayList<>();
        this.body.add(new Point(startX, startY));
        this.body.add(new Point(startX - 1, startY));
        this.body.add(new Point(startX - 2, startY));
        this.direction = Direction.RIGHT;
    }

    public Point getHead() {
        return body.get(0);
    }

    /** 返回只读视图，防止界面层意外修改蛇身 */
    public List<Point> getBody() {
        return Collections.unmodifiableList(body);
    }

    public Direction getDirection() {
        return direction;
    }

    /** 一帧内不允许反向 */
    public void setDirection(Direction newDirection) {
        if (newDirection != null && !direction.isOpposite(newDirection)) {
            this.direction = newDirection;
        }
    }

    /** 计算下一格蛇头位置，不改动蛇身 */
    public Point nextHead() {
        Point head = getHead();
        return new Point(head.getX() + direction.getDx(),
                         head.getY() + direction.getDy());
    }

    /** 移动一格：加新头、去尾；grow 为 true 时不去尾（吃到食物） */
    public void move(boolean grow) {
        body.add(0, nextHead());
        if (!grow) {
            body.remove(body.size() - 1);
        }
    }

    public boolean hitsWall(int cols, int rows) {
        Point h = getHead();
        return h.getX() < 0 || h.getX() >= cols || h.getY() < 0 || h.getY() >= rows;
    }

    /** 撞到自己：蛇头与除自己外的任意一节重合 */
    public boolean hitsSelf() {
        Point h = getHead();
        for (int i = 1; i < body.size(); i++) {
            if (h.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    /** 某个格子是否被蛇身占据，食物生成时用来避让 */
    public boolean occupies(Point p) {
        return body.contains(p);
    }

    public int length() {
        return body.size();
    }

    /** 实现 Renderable：逐节绘制蛇身，蛇头用亮色区分 */
    @Override
    public void render(GraphicsContext g, int cell) {
        for (int i = 0; i < body.size(); i++) {
            Point p = body.get(i);
            g.setFill(i == 0 ? Color.web("#7ee787") : Color.web("#39c568"));
            g.fillRect(p.getX() * cell + 1, p.getY() * cell + 1, cell - 2, cell - 2);
        }
    }
}
