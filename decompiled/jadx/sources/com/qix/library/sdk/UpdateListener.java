package com.qix.library.sdk;

/* JADX INFO: loaded from: classes3.dex */
public interface UpdateListener {
    void onResponseUpdateProgress(float f10);

    void onResponseUpdateRequest(int i10);

    void onReturnNewVersionInfo(int i10, String str, int i11);

    void onUpdateCompleted();

    void onUpdateError();
}
