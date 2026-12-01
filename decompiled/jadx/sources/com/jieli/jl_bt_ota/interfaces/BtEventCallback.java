package com.jieli.jl_bt_ota.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.CommandBase;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BtEventCallback implements IBluetoothCallback {
    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onAdapterStatus(boolean z10, boolean z11) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothCallback
    public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i10, int i11) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i10) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothCallback
    public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onDiscoveryStatus(boolean z10, boolean z11) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothCallback
    public void onError(BaseError baseError) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i10) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothCallback
    public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothCallback
    public void onReceiveCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
    }
}
