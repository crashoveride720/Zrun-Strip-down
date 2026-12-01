package com.jieli.jl_rcsp.task;

/* JADX INFO: loaded from: classes4.dex */
public interface ITask {
    void cancel(byte b10);

    boolean isRun();

    void setListener(TaskListener taskListener);

    void start();
}
