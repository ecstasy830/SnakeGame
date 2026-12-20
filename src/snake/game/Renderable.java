package snake.game;

import javafx.scene.canvas.GraphicsContext;

/**
 * 渲染契约：任何可绘制对象都实现此接口。
 * Snake 与 Food 各自实现 render，界面层只持有 Renderable 引用即可绘制，
 * 这就是「接口与多态」知识点在项目中的落点。
 */
public interface Renderable {
    void render(GraphicsContext g, int cell);
}
