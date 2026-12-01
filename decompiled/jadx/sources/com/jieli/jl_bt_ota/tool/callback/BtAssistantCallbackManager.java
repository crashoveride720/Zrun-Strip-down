package com.jieli.jl_bt_ota.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;

/* JADX INFO: loaded from: classes4.dex */
public class BtAssistantCallbackManager extends BaseCallbackHelper<OnBtAssistantCallback> {
    public void onA2dpStatus(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.tool.callback.a
            @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
            public final void onHandle(Object obj) {
                ((OnBtAssistantCallback) obj).onA2dpStatus(bluetoothDevice, i10);
            }
        });
    }

    public void onAdapterStatus(final boolean z10, final boolean z11) {
        callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.tool.callback.e
            @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
            public final void onHandle(Object obj) {
                ((OnBtAssistantCallback) obj).onAdapterStatus(z10, z11);
            }
        });
    }

    public void onBtDeviceConnection(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.tool.callback.d
            @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
            public final void onHandle(Object obj) {
                ((OnBtAssistantCallback) obj).onBtDeviceConnection(bluetoothDevice, i10);
            }
        });
    }

    public void onDiscovery(final BluetoothDevice bluetoothDevice, final BleScanMessage bleScanMessage) {
        callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.tool.callback.b
            @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
            public final void onHandle(Object obj) {
                ((OnBtAssistantCallback) obj).onDiscovery(bluetoothDevice, bleScanMessage);
            }
        });
    }

    public void onDiscoveryStatus(final boolean z10, final boolean z11) {
        callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.tool.callback.c
            @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
            public final void onHandle(Object obj) {
                ((OnBtAssistantCallback) obj).onDiscoveryStatus(z10, z11);
            }
        });
    }

    public void onHfpStatus(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.tool.callback.f
            @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
            public final void onHandle(Object obj) {
                ((OnBtAssistantCallback) obj).onHfpStatus(bluetoothDevice, i10);
            }
        });
    }
}
