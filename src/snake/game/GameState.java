package snake.game;

/** 游戏状态：一个枚举管住所有界面分支，避免用多个 boolean 互相打架。 */
public enum GameState {
    READY, RUNNING, PAUSED, OVER
}
