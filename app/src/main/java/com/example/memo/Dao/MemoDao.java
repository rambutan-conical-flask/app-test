package com.example.memo.Dao;



import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;


import com.example.memo.entity.Memo;

import java.util.List;

@Dao // 标记为Dao接口
public interface MemoDao {
    // 插入一条备忘录（onConflict = OnConflictStrategy.REPLACE：重复时替换）
    @Insert
    void insertMemo(Memo memo);

    // 更新一条备忘录
    @Update
    void updateMemo(Memo memo);

    // 删除一条备忘录
    @Delete
    void deleteMemo(Memo memo);

    // 删除所有备忘录
    @Query("DELETE FROM memo_table")
    void deleteAllMemos();

    // 查询所有备忘录（按更新时间降序排列）
    @Query("SELECT * FROM memo_table ORDER BY updateTime DESC")
    LiveData<List<Memo>> getAllMemos();

    // 根据id查询备忘录
    @Query("SELECT * FROM memo_table WHERE id = :memoId")
    LiveData<Memo> getMemoById(long memoId);
}