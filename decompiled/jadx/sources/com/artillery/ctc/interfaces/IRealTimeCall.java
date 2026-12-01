package com.artillery.ctc.interfaces;

import androidx.annotation.Keep;
import com.artillery.ctc.CtHelper;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface IRealTimeCall {
    void onClose();

    void onReady(CtHelper ctHelper);

    void onResult(String str);
}
