package com.iflytek.sparkchain.core.ist;

/* JADX INFO: loaded from: classes4.dex */
public interface ISTCallbacks {
    void onError(IST.ISTError iSTError, Object obj);

    void onProcess(String str, Object obj);

    void onResult(IST.ISTResult iSTResult, Object obj);
}
