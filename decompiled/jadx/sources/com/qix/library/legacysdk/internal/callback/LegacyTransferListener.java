package com.qix.library.legacysdk.internal.callback;

/* JADX INFO: loaded from: classes3.dex */
public interface LegacyTransferListener {
    void onBegin();

    void onCancel(int i10);

    void onError(int i10, String str);

    void onProgress(int i10);

    void onSuccess();
}
