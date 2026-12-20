package snake.ui;

import javafx.scene.Parent;
import javafx.scene.Scene;
import snake.App;

/**
 * 界面基类（抽象类 + 继承与多态知识点）：
 * 三个界面都继承它，App 只持有 BaseView 引用即可切换场景。
 */
public abstract class BaseView {

    protected final App app;

    protected BaseView(App app) {
        this.app = app;
    }

    /** 界面根节点 */
    public abstract Parent getRoot();

    /** 窗口标题 */
    public abstract String getTitle();

    /** Scene 创建完成后的回调，供需要键盘事件的界面覆写 */
    public void onSceneReady(Scene scene) { }

    /** 离开该界面时的清理，例如停止 AnimationTimer */
    public void onLeave() { }
}
