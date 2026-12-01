package com.jieli.bluetooth_connect.tool.task;

/* JADX INFO: loaded from: classes4.dex */
public interface TaskObserver {
    void onCancel(int i10);

    void onProgress(int i10);

    void onStart();

    void onStop(int i10, String str);
}
