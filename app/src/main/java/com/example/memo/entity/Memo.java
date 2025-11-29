package com.example.memo.entity;



import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "memo_table") // 数据库表名
public class Memo {
    @PrimaryKey(autoGenerate = true) // 自增主键
    private long id;
    private String title; // 备忘录标题
    private String content; // 备忘录内容
    private long createTime; // 创建时间（时间戳）
    private long updateTime; // 更新时间（时间戳）

    // 构造方法（不含id，因为自增）
    public Memo(String title, String content, long createTime, long updateTime) {
        this.title = title;
        this.content = content;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    // Getter和Setter（必须实现，Room需要访问字段）
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public long getCreateTime() { return createTime; }
    public void setCreateTime(long createTime) { this.createTime = createTime; }
    public long getUpdateTime() { return updateTime; }
    public void setUpdateTime(long updateTime) { this.updateTime = updateTime; }
}
