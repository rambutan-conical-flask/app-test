package com.example.memo.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.memo.entity.Memo;
import com.example.memo.repository.MemoRepository;

import java.util.List;

public class MemoViewModel extends AndroidViewModel {
    private final MemoRepository repository;
    private final LiveData<List<Memo>> allMemos;

    public MemoViewModel(@NonNull Application application) {
        super(application);
        repository = new MemoRepository(application);
        allMemos = repository.getAllMemos();
    }

    // 暴露数据给UI
    public LiveData<List<Memo>> getAllMemos() {
        return allMemos;
    }

    public LiveData<Memo> getMemoById(long memoId) {
        return repository.getMemoById(memoId);
    }

    // 代理数据操作（UI通过ViewModel调用仓库，不直接操作仓库）
    public void insert(Memo memo) {
        repository.insert(memo);
    }

    public void update(Memo memo) {
        repository.update(memo);
    }

    public void delete(Memo memo) {
        repository.delete(memo);
    }

    public void deleteAll() {
        repository.deleteAll();
    }
}