package com.example.memo.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.memo.Dao.MemoDao;
import com.example.memo.database.MemoDatabase;
import com.example.memo.entity.Memo;
import com.example.memo.utils.DatabaseAsyncTask;

import java.util.List;

public class MemoRepository {
    private final MemoDao memoDao;
    private final LiveData<List<Memo>> allMemos;

    public MemoRepository(Application application) {
        MemoDatabase database = MemoDatabase.getDatabase(application);
        memoDao = database.memoDao();
        allMemos = memoDao.getAllMemos();
    }

    // 暴露数据（LiveData自动在主线程观察）
    public LiveData<List<Memo>> getAllMemos() {
        return allMemos;
    }

    public LiveData<Memo> getMemoById(long memoId) {
        return memoDao.getMemoById(memoId);
    }

    // 插入（异步）
    public void insert(Memo memo) {
        new DatabaseAsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackgroundAsync(Void... voids) {
                memoDao.insertMemo(memo);
                return null;
            }
        }.execute();
    }

    // 更新（异步）
    public void update(Memo memo) {
        new DatabaseAsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackgroundAsync(Void... voids) {
                memoDao.updateMemo(memo);
                return null;
            }
        }.execute();
    }

    // 删除（异步）
    public void delete(Memo memo) {
        new DatabaseAsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackgroundAsync(Void... voids) {
                memoDao.deleteMemo(memo);
                return null;
            }
        }.execute();
    }

    // 删除所有（异步）
    public void deleteAll() {
        new DatabaseAsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackgroundAsync(Void... voids) {
                memoDao.deleteAllMemos();
                return null;
            }
        }.execute();
    }
}