package com.qix.library.legacysdk.internal.callback;

import com.qix.library.legacysdk.internal.model.LegacyDeviceInfo;

/* JADX INFO: loaded from: classes3.dex */
public interface LegacyDeviceInfoListener {
    void onError(int i10, String str);

    void onSuccess(LegacyDeviceInfo legacyDeviceInfo);
}
