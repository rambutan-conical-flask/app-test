package com.example.memo.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.memo.R;
import com.example.memo.databinding.ActivityMainBinding;
import com.example.memo.entity.Memo;
import com.example.memo.viewmodel.MemoViewModel;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements MemoAdapter.OnMemoClickListener {
    private ActivityMainBinding binding;
    private MemoViewModel memoViewModel;
    private MemoAdapter memoAdapter;
    private static final int REQUEST_CODE_EDIT = 100; // 编辑页面请求码

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        // 绑定 Toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar_schedule);

        // 左侧返回按钮 → 回到主页面
        toolbar.setNavigationOnClickListener(v -> finish());

        // 初始化RecyclerView
        initRecyclerView();

        // 初始化ViewModel
        memoViewModel = new ViewModelProvider(this).get(MemoViewModel.class);

        // 观察备忘录数据变化（LiveData自动更新UI）
        memoViewModel.getAllMemos().observe(this, memos -> {
            memoAdapter.setMemoList(memos);
        });


        // 新增备忘录按钮点击事件
        binding.fabAddMemo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EditMemoActivity.class);
            startActivityForResult(intent, REQUEST_CODE_EDIT);
        });



    }




    // 初始化RecyclerView
    private void initRecyclerView() {
        memoAdapter = new MemoAdapter(new ArrayList<>(), this);
        binding.rvMemoList.setLayoutManager(new LinearLayoutManager(this));
        binding.rvMemoList.setAdapter(memoAdapter);
    }






    // 点击备忘录项：进入编辑页面
    @Override
    public void onMemoClick(Memo memo) {
        Intent intent = new Intent(MainActivity.this, EditMemoActivity.class);
        intent.putExtra("MEMO_ID", memo.getId()); // 传递备忘录ID
        startActivityForResult(intent, REQUEST_CODE_EDIT);
    }

    // 长按备忘录项：删除备忘录
    @Override
    public void onMemoLongClick(Memo memo) {
        memoViewModel.delete(memo);
        Toast.makeText(this, "record deleted", Toast.LENGTH_SHORT).show();
    }

    // 接收编辑页面返回结果（新增/修改后刷新列表）
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_EDIT && resultCode == RESULT_OK) {
            Toast.makeText(this, "saved" , Toast.LENGTH_SHORT).show();
        }
    }
}