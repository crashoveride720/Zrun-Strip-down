package com.artillery.ctc.interfaces;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface IResultCallback {
    void onFail(Integer num, String str);

    void onSuccess(String str);
}
