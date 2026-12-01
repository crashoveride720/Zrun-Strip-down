package com.baidu.tts.client.model;

/* JADX INFO: loaded from: classes3.dex */
public interface OnDownloadListener {
    void onFinish(String str, int i10);

    void onProgress(String str, long j10, long j11);

    void onStart(String str);
}
