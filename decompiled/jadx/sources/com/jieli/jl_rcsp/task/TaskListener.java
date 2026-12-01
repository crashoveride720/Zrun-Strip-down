package com.jieli.jl_rcsp.task;

/* JADX INFO: loaded from: classes4.dex */
public interface TaskListener {
    void onBegin();

    void onCancel(int i10);

    void onError(int i10, String str);

    void onFinish();

    void onProgress(int i10);
}
