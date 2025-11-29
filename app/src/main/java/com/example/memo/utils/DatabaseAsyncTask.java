package com.example.memo.utils;

import android.os.AsyncTask;

// 通用Room异步任务类（支持增删改查）
public abstract class DatabaseAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    @Override
    protected Result doInBackground(Params... params) {
        return doInBackgroundAsync(params);
    }

    // 子类实现具体的数据库操作（子线程中执行）
    protected abstract Result doInBackgroundAsync(Params... params);

    // 可选：任务执行完成后的回调（主线程）
    @Override
    protected void onPostExecute(Result result) {
        super.onPostExecute(result);
        onPostExecuteAsync(result);
    }

    protected void onPostExecuteAsync(Result result) {}
}