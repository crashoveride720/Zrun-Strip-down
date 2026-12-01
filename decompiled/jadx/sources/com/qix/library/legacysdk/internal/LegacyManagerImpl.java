package com.qix.library.legacysdk.internal;

import android.content.Context;
import com.qix.library.legacysdk.internal.callback.LegacyConnectionListener;
import com.qix.library.legacysdk.internal.callback.LegacyDeviceInfoListener;
import com.qix.library.legacysdk.internal.callback.LegacyScanListener;
import com.qix.library.legacysdk.internal.callback.LegacyTransferListener;
import com.qix.library.legacysdk.internal.connection.LegacyConnection;
import com.qix.library.legacysdk.internal.model.ConnectionState;
import com.qix.library.legacysdk.internal.model.LegacyDeviceInfo;
import com.qix.library.legacysdk.internal.transfer.LegacyFileTransfer;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyManagerImpl implements LegacyManager {
    private final LegacyConnection connection;
    private final LegacyFileTransfer transfer;

    public LegacyManagerImpl(Context context) {
        LegacyConnection legacyConnection = new LegacyConnection(context);
        this.connection = legacyConnection;
        legacyConnection.init();
        this.transfer = new LegacyFileTransfer(legacyConnection);
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public void cancelTransfer() {
        this.transfer.cancel();
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public void connect(String str, LegacyConnectionListener legacyConnectionListener) {
        this.connection.connect(str, legacyConnectionListener);
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public ConnectionState connectionState() {
        return this.connection.currentState();
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public LegacyDeviceInfo deviceInfo() {
        return this.connection.currentInfo();
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public void disconnect() {
        this.transfer.cancel();
        this.connection.disconnect();
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public void getDeviceInfo(LegacyDeviceInfoListener legacyDeviceInfoListener) {
        this.connection.getDeviceInfo(legacyDeviceInfoListener);
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public void sendFile(String str, LegacyTransferListener legacyTransferListener) {
        this.transfer.sendFile(str, legacyTransferListener);
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public boolean sendLanguage(int i10) {
        return this.connection.sendLanguage(i10);
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public boolean sendTime() {
        return this.connection.sendTime();
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public void startScan(LegacyScanListener legacyScanListener) {
        this.connection.startScan(legacyScanListener);
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public void stopScan() {
        this.connection.stopScan();
    }

    @Override // com.qix.library.legacysdk.internal.LegacyManager
    public boolean syncLanguage() {
        return this.connection.sendLanguage(LanguageCodeMapper.systemLanguageCode());
    }
}
