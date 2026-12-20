package snake.model;

/** 玩家数据对象：封装 private 属性 + getter/setter，体现「封装」知识点。 */
public class Player {
    private int id;
    private String nickname;
    private String createdAt;

    public Player() { }

    public Player(int id, String nickname, String createdAt) {
        this.id = id;
        this.nickname = nickname;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
