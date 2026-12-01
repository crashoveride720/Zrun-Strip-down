package com.jieli.bluetooth_connect.tool.callback;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;

/* JADX INFO: loaded from: classes4.dex */
public class BtPairEventCbManager extends BaseCbManager<OnBtDevicePairListener> implements OnBtDevicePairListener {
    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnBtDevicePairListener onBtDevicePairListener) {
        return super.addListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void destroy() {
        super.destroy();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
    public void onAdapterStatus(final boolean z10, final boolean z11) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.c1
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((OnBtDevicePairListener) obj).onAdapterStatus(z10, z11);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
    public void onBtDeviceBond(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.e1
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((OnBtDevicePairListener) obj).onBtDeviceBond(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
    public void onDeviceUuids(final BluetoothDevice bluetoothDevice, final ParcelUuid[] parcelUuidArr) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.d1
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((OnBtDevicePairListener) obj).onDeviceUuids(bluetoothDevice, parcelUuidArr);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
    public void onPairError(final BluetoothDevice bluetoothDevice, final ErrorInfo errorInfo) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.b1
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((OnBtDevicePairListener) obj).onPairError(bluetoothDevice, errorInfo);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnBtDevicePairListener onBtDevicePairListener) {
        return super.removeListener(onBtDevicePairListener);
    }
}
