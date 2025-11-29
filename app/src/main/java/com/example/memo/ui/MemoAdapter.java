package com.example.memo.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.memo.R;
import com.example.memo.entity.Memo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MemoAdapter extends RecyclerView.Adapter<MemoAdapter.MemoViewHolder> {
    private List<Memo> memoList;
    private OnMemoClickListener listener;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    // 点击事件接口
    public interface OnMemoClickListener {
        void onMemoClick(Memo memo); // 点击备忘录项
        void onMemoLongClick(Memo memo); // 长按备忘录项（用于删除）
    }

    public MemoAdapter(List<Memo> memoList, OnMemoClickListener listener) {
        this.memoList = memoList;
        this.listener = listener;
    }

    // 更新列表数据
    public void setMemoList(List<Memo> memoList) {
        this.memoList = memoList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MemoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_memo, parent, false);
        return new MemoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemoViewHolder holder, int position) {
        Memo memo = memoList.get(position);
        holder.tvTitle.setText(memo.getTitle());
        holder.tvContent.setText(memo.getContent());
        // 格式化更新时间
        String updateTime = dateFormat.format(new Date(memo.getUpdateTime()));
        holder.tvTime.setText(updateTime);

        // 点击事件
        holder.itemView.setOnClickListener(v -> listener.onMemoClick(memo));
        // 长按事件
        holder.itemView.setOnLongClickListener(v -> {
            listener.onMemoLongClick(memo);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return memoList == null ? 0 : memoList.size();
    }

    // ViewHolder
    static class MemoViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvTime;

        public MemoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_memo_title);
            tvContent = itemView.findViewById(R.id.tv_memo_content);
            tvTime = itemView.findViewById(R.id.tv_memo_time);
        }
    }
}