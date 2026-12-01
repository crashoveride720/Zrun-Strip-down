package com.android.mltcode.paycertification.call;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface VerificationListener {
    void onError(int i10);

    void onSuccess();

    void onUnknown(int i10);
}
