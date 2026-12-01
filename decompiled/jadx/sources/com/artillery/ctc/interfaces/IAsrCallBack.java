package com.artillery.ctc.interfaces;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface IAsrCallBack {
    void onFail(int i10, String str);

    void onSucceed(String str, byte[] bArr, String str2);
}
