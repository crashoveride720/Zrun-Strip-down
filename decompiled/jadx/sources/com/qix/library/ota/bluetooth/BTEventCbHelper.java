package com.qix.library.ota.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.qix.library.ota.model.BleScanInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class BTEventCbHelper extends OnBTEventCallback {
    private final List<OnBTEventCallback> callbacks = new ArrayList();
    private final Handler uiHandler = new Handler(Looper.getMainLooper());

    private final void callbackEvent(CallbackImpl<OnBTEventCallback> callbackImpl) {
        if (callbackImpl == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(this.callbacks, callbackImpl);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            callbackRunnable.run();
        } else {
            this.uiHandler.post(callbackRunnable);
        }
    }

    @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
    public void onAdapterChange(final boolean z10) {
        callbackEvent(new CallbackImpl<OnBTEventCallback>() { // from class: com.qix.library.ota.bluetooth.BTEventCbHelper.onAdapterChange.1
            @Override // com.qix.library.ota.bluetooth.CallbackImpl
            public void onCallback(OnBTEventCallback onBTEventCallback) {
                onBTEventCallback.getClass();
                onBTEventCallback.onAdapterChange(z10);
            }
        });
    }

    @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
    public void onBleMtuChange(final BluetoothDevice bluetoothDevice, final int i10, final int i11) {
        callbackEvent(new CallbackImpl<OnBTEventCallback>() { // from class: com.qix.library.ota.bluetooth.BTEventCbHelper.onBleMtuChange.1
            @Override // com.qix.library.ota.bluetooth.CallbackImpl
            public void onCallback(OnBTEventCallback onBTEventCallback) {
                onBTEventCallback.getClass();
                onBTEventCallback.onBleMtuChange(bluetoothDevice, i10, i11);
            }
        });
    }

    @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
    public void onDeviceConnection(final BluetoothDevice bluetoothDevice, final int i10, final int i11) {
        callbackEvent(new CallbackImpl<OnBTEventCallback>() { // from class: com.qix.library.ota.bluetooth.BTEventCbHelper.onDeviceConnection.1
            @Override // com.qix.library.ota.bluetooth.CallbackImpl
            public void onCallback(OnBTEventCallback onBTEventCallback) {
                onBTEventCallback.getClass();
                onBTEventCallback.onDeviceConnection(bluetoothDevice, i10, i11);
            }
        });
    }

    @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
    public void onDiscovery(final BluetoothDevice bluetoothDevice, final BleScanInfo bleScanInfo) {
        callbackEvent(new CallbackImpl<OnBTEventCallback>() { // from class: com.qix.library.ota.bluetooth.BTEventCbHelper.onDiscovery.1
            @Override // com.qix.library.ota.bluetooth.CallbackImpl
            public void onCallback(OnBTEventCallback onBTEventCallback) {
                onBTEventCallback.getClass();
                onBTEventCallback.onDiscovery(bluetoothDevice, bleScanInfo);
            }
        });
    }

    @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
    public void onDiscoveryChange(final boolean z10, final int i10) {
        callbackEvent(new CallbackImpl<OnBTEventCallback>() { // from class: com.qix.library.ota.bluetooth.BTEventCbHelper.onDiscoveryChange.1
            @Override // com.qix.library.ota.bluetooth.CallbackImpl
            public void onCallback(OnBTEventCallback onBTEventCallback) {
                onBTEventCallback.getClass();
                onBTEventCallback.onDiscoveryChange(z10, i10);
            }
        });
    }

    @Override // com.qix.library.ota.bluetooth.OnBTEventCallback
    public void onReceiveData(final BluetoothDevice bluetoothDevice, final int i10, final UUID uuid, final byte[] bArr) {
        callbackEvent(new CallbackImpl<OnBTEventCallback>() { // from class: com.qix.library.ota.bluetooth.BTEventCbHelper.onReceiveData.1
            @Override // com.qix.library.ota.bluetooth.CallbackImpl
            public void onCallback(OnBTEventCallback onBTEventCallback) {
                onBTEventCallback.getClass();
                onBTEventCallback.onReceiveData(bluetoothDevice, i10, uuid, bArr);
            }
        });
    }

    public final void registerCallback(OnBTEventCallback onBTEventCallback) {
        onBTEventCallback.getClass();
        if (this.callbacks.contains(onBTEventCallback)) {
            return;
        }
        this.callbacks.add(onBTEventCallback);
    }

    public final void release() {
        this.callbacks.clear();
        this.uiHandler.removeCallbacksAndMessages(null);
    }

    public final void unregisterCallback(OnBTEventCallback onBTEventCallback) {
        onBTEventCallback.getClass();
        if (this.callbacks.isEmpty()) {
            return;
        }
        this.callbacks.remove(onBTEventCallback);
    }
}
