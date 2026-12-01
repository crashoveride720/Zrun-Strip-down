package com.qix.library.legacysdk.internal;

import com.qix.library.legacysdk.internal.callback.LegacyConnectionListener;
import com.qix.library.legacysdk.internal.callback.LegacyDeviceInfoListener;
import com.qix.library.legacysdk.internal.callback.LegacyScanListener;
import com.qix.library.legacysdk.internal.callback.LegacyTransferListener;
import com.qix.library.legacysdk.internal.model.ConnectionState;
import com.qix.library.legacysdk.internal.model.LegacyDeviceInfo;

/* JADX INFO: loaded from: classes3.dex */
public interface LegacyManager {
    void cancelTransfer();

    void connect(String str, LegacyConnectionListener legacyConnectionListener);

    ConnectionState connectionState();

    LegacyDeviceInfo deviceInfo();

    void disconnect();

    void getDeviceInfo(LegacyDeviceInfoListener legacyDeviceInfoListener);

    void sendFile(String str, LegacyTransferListener legacyTransferListener);

    boolean sendLanguage(int i10);

    boolean sendTime();

    void startScan(LegacyScanListener legacyScanListener);

    void stopScan();

    boolean syncLanguage();
}
