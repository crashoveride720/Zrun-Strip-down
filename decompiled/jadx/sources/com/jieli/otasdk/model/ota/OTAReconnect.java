package com.jieli.otasdk.model.ota;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public final class OTAReconnect extends OTAState {
    private boolean isNewWay;
    private String reconnectAddress;

    public OTAReconnect(BluetoothDevice bluetoothDevice, String str, boolean z10) {
        super(3, bluetoothDevice);
        this.reconnectAddress = str;
        this.isNewWay = z10;
    }

    public final String getReconnectAddress() {
        return this.reconnectAddress;
    }

    public final boolean isNewWay() {
        return this.isNewWay;
    }

    public final void setNewWay(boolean z10) {
        this.isNewWay = z10;
    }

    public final void setReconnectAddress(String str) {
        this.reconnectAddress = str;
    }

    @Override // com.jieli.otasdk.model.ota.OTAState
    public String toString() {
        return "OTAReconnect(reconnectAddress=" + this.reconnectAddress + ", isNewWay=" + this.isNewWay + ")";
    }
}
