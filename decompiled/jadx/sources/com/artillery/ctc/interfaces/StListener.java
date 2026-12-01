package com.artillery.ctc.interfaces;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface StListener {
    void onAsrEnd(String str);

    void onAsrResult(boolean z10, String str);

    void onBegin();

    void onCompleted(int i10);

    void onError(String str);

    void onFlushChunk();

    void onInit(boolean z10, String str);

    void onTTSEnd(byte[] bArr);

    void onTTSResult(byte[] bArr);

    void onTraslateEnd(String str);

    void onTraslateResult(boolean z10, String str);
}
