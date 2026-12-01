package com.jieli.jl_bt_ota.interfaces.p256bt;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.model.BleScanMessage;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OnBtAssistantCallback implements IBtAssistantCallback {
    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onAdapterStatus(boolean z10, boolean z11) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i10) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onDiscoveryStatus(boolean z10, boolean z11) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i10) {
    }
}
