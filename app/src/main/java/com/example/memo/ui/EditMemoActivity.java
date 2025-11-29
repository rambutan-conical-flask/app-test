package com.example.memo.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.memo.R;
import com.example.memo.databinding.ActivityEditMemoBinding;
import com.example.memo.entity.Memo;
import com.example.memo.viewmodel.MemoViewModel;
import com.google.android.material.appbar.MaterialToolbar;

public class EditMemoActivity extends AppCompatActivity {
    private ActivityEditMemoBinding binding;
    private MemoViewModel memoViewModel;
    private long memoId = -1; // 备忘录ID（-1表示新增）
    private Memo currentMemo;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditMemoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 绑定 Toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar_schedule);

        // 左侧返回按钮 → 回到主页面
        toolbar.setNavigationOnClickListener(v -> finish());

        // 初始化ViewModel
        memoViewModel = new ViewModelProvider(this).get(MemoViewModel.class);

        // 接收备忘录ID（如果是编辑模式）
        if (getIntent().hasExtra("MEMO_ID")) {
            memoId = getIntent().getLongExtra("MEMO_ID", -1);
            loadMemoData(memoId); // 加载已有备忘录数据
        }

        // 保存按钮点击事件
        binding.btnSaveMemo.setOnClickListener(v -> saveMemo());
    }

    // 加载已有备忘录数据（编辑模式）
    private void loadMemoData(long memoId) {
        memoViewModel.getMemoById(memoId).observe(this, memo -> {
            if (memo != null) {
                currentMemo = memo;
                binding.etMemoTitle.setText(memo.getTitle());
                binding.etMemoContent.setText(memo.getContent());
            }
        });
    }

    // 保存备忘录（新增或更新）
    private void saveMemo() {
        String title = binding.etMemoTitle.getText().toString().trim();
        String content = binding.etMemoContent.getText().toString().trim();

        // 校验输入
        if (title.isEmpty()) {
            Toast.makeText(this, "title could not empty", Toast.LENGTH_SHORT).show();
            return;
        }

        long currentTime = System.currentTimeMillis(); // 当前时间戳

        if (memoId == -1) {
            // 新增模式：创建新备忘录
            Memo newMemo = new Memo(title, content, currentTime, currentTime);
            memoViewModel.insert(newMemo);
        } else {
            // 编辑模式：更新已有备忘录
            currentMemo.setTitle(title);
            currentMemo.setContent(content);
            currentMemo.setUpdateTime(currentTime);
            memoViewModel.update(currentMemo);
        }

        // 保存成功，返回主界面
        setResult(RESULT_OK);
        finish();
    }
}