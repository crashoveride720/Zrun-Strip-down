package com.qix.library.legacysdk.internal.callback;

import com.qix.library.legacysdk.internal.model.ConnectionState;

/* JADX INFO: loaded from: classes3.dex */
public interface LegacyConnectionListener {
    void onBindSuccess(String str);

    void onError(int i10, String str);

    void onStateChanged(ConnectionState connectionState);
}
