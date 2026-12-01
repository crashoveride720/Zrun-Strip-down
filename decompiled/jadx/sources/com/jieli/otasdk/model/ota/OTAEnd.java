package com.jieli.otasdk.model.ota;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public final class OTAEnd extends OTAState {
    private final int code;
    private String message;

    public OTAEnd(BluetoothDevice bluetoothDevice, int i10, String str) {
        super(0, bluetoothDevice);
        this.code = i10;
        this.message = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    @Override // com.jieli.otasdk.model.ota.OTAState
    public String toString() {
        return "OTAEnd(code=" + this.code + ", message=" + this.message + ")";
    }
}
