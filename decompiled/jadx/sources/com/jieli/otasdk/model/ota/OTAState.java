package com.jieli.otasdk.model.ota;

import android.bluetooth.BluetoothDevice;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes4.dex */
public class OTAState {
    public static final Companion Companion = new Companion(null);
    public static final int OTA_STATE_IDLE = 0;
    public static final int OTA_STATE_RECONNECT = 3;
    public static final int OTA_STATE_START = 1;
    public static final int OTA_STATE_WORKING = 2;
    private BluetoothDevice device;
    private final int state;

    public /* synthetic */ OTAState(int i10, BluetoothDevice bluetoothDevice, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, bluetoothDevice);
    }

    public final BluetoothDevice getDevice() {
        return this.device;
    }

    public final int getState() {
        return this.state;
    }

    public final void setDevice(BluetoothDevice bluetoothDevice) {
        this.device = bluetoothDevice;
    }

    public String toString() {
        return "OTAState(state=" + this.state + ", device=" + this.device + ")";
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public OTAState(int i10, BluetoothDevice bluetoothDevice) {
        this.state = i10;
        this.device = bluetoothDevice;
    }
}
