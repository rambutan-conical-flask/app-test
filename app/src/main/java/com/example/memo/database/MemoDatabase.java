package com.example.memo.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.Dao;

import com.example.memo.Dao.MemoDao;
import com.example.memo.entity.Memo;

@Database(entities = {Memo.class}, version = 1, exportSchema = false)
public abstract class MemoDatabase extends RoomDatabase {
    private static volatile MemoDatabase INSTANCE;

    public abstract MemoDao memoDao();

    public static MemoDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (MemoDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    MemoDatabase.class,
                                    "memo_database"
                            )
                            // 移除这行：不允许主线程查询
                            // .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}