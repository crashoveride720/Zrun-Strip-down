package com.qix.library.ota;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.impl.RcspAuth;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.qix.library.ota.bluetooth.BluetoothHelper;
import com.qix.library.ota.bluetooth.OnBTEventCallback;
import com.qix.library.utils.AppUtil;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class OTAManager extends BluetoothOTAManager {
    private final BluetoothHelper bluetoothHelper;
    private final OTAManager$btEventCallback$1 btEventCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.qix.library.ota.OTAManager$btEventCallback$1, com.qix.library.ota.bluetooth.OnBTEventCallback] */
    public OTAManager(Context context) {
        super(context);
        context.getClass();
        BluetoothHelper companion = BluetoothHelper.Companion.getInstance();
        this.bluetoothHelper = companion;
        ?? r10 = new OnBTEventCallback() { // from class: com.qix.library.ota.OTAManager$btEventCallback$1
            @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
            public void onBleMtuChange(BluetoothDevice bluetoothDevice, int i10, int i11) {
                super.onBleMtuChange(bluetoothDevice, i10, i11);
                OTAManager oTAManager = this.this$0;
                oTAManager.onMtuChanged(oTAManager.bluetoothHelper.getConnectedGatt(), i10, i11);
            }

            @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
            public void onDeviceConnection(BluetoothDevice bluetoothDevice, int i10, int i11) {
                super.onDeviceConnection(bluetoothDevice, i10, i11);
                int iChangeConnectStatus = AppUtil.changeConnectStatus(i11);
                JL_Log.m62337i(((BluetoothOTAManager) this.this$0).TAG, "onConnection >>> device : " + this.this$0.printDeviceInfo(bluetoothDevice) + ", way = " + i10 + " status ：" + i11 + ", change status : " + iChangeConnectStatus);
                this.this$0.onBtDeviceConnection(bluetoothDevice, iChangeConnectStatus);
            }

            @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
            public void onReceiveData(BluetoothDevice bluetoothDevice, int i10, UUID uuid, byte[] bArr) {
                super.onReceiveData(bluetoothDevice, i10, uuid, bArr);
                JL_Log.m62333d(((BluetoothOTAManager) this.this$0).TAG, "onReceiveData >>> " + this.this$0.printDeviceInfo(bluetoothDevice) + ", way = " + i10 + ",\nuuid = " + uuid + ", data ：" + CHexConver.byte2HexStr(bArr) + " ");
                this.this$0.onReceiveDeviceData(bluetoothDevice, bArr);
            }
        };
        this.btEventCallback = r10;
        BluetoothOTAConfigure bluetoothOTAConfigure = new BluetoothOTAConfigure();
        bluetoothOTAConfigure.setPriority(0);
        bluetoothOTAConfigure.setUseReconnect(false);
        bluetoothOTAConfigure.setUseAuthDevice(true);
        bluetoothOTAConfigure.setMtu(20);
        bluetoothOTAConfigure.setNeedChangeMtu(false);
        bluetoothOTAConfigure.setUseJLServer(false);
        configure(bluetoothOTAConfigure);
        RcspAuth.setAuthTimeout(5000L);
        companion.registerCallback(r10);
        if (companion.isConnected()) {
            onMtuChanged(companion.getConnectedGatt(), companion.getBleMtu() + 3, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String printDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.context, bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void connectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        if (this.bluetoothHelper.connectBleDevice(bluetoothDevice)) {
            return;
        }
        onBtDeviceConnection(bluetoothDevice, 2);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void disconnectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        this.bluetoothHelper.disconnectDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public BluetoothGatt getConnectedBluetoothGatt() {
        return this.bluetoothHelper.getConnectedGatt();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public BluetoothDevice getConnectedDevice() {
        return this.bluetoothHelper.getConnectedDevice();
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothOTAManager, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        super.release();
        this.bluetoothHelper.unregisterCallback(this.btEventCallback);
        this.bluetoothHelper.destroy();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.m62333d(this.TAG, "sendDataToDevice : device = " + printDeviceInfo(bluetoothDevice) + "\ndata = [" + CHexConver.byte2HexStr(bArr) + "]");
        return this.bluetoothHelper.writeDataToDevice(bluetoothDevice, bArr);
    }

    public final void setReconnectAddr(String str) {
    }
}
