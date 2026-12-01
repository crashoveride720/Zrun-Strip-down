package com.jieli.otasdk.model.ota;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public final class OTAWorking extends OTAState {
    private float progress;
    private int type;

    public OTAWorking(BluetoothDevice bluetoothDevice, int i10, float f10) {
        super(2, bluetoothDevice);
        this.type = i10;
        this.progress = f10;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getType() {
        return this.type;
    }

    public final void setProgress(float f10) {
        this.progress = f10;
    }

    public final void setType(int i10) {
        this.type = i10;
    }

    @Override // com.jieli.otasdk.model.ota.OTAState
    public String toString() {
        return "OTAWorking(type=" + this.type + ", progress=" + this.progress + ")";
    }
}
