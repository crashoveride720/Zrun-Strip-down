package com.qix.library.legacysdk.internal.callback;

import com.qix.library.legacysdk.internal.model.LegacyDevice;

/* JADX INFO: loaded from: classes3.dex */
public interface LegacyScanListener {
    void onDeviceFound(LegacyDevice legacyDevice);

    void onScanFailed(int i10, String str);

    void onScanFinished();
}
