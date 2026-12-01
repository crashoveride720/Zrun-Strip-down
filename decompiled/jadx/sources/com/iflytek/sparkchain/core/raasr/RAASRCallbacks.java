package com.iflytek.sparkchain.core.raasr;

/* JADX INFO: loaded from: classes4.dex */
public interface RAASRCallbacks {
    void onError(RAASR.RaAsrError raAsrError, Object obj);

    void onProcess(double d10, double d11, double d12, double d13, Object obj);

    void onResult(RAASR.RaAsrResult raAsrResult, Object obj);
}
