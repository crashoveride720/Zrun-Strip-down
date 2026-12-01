package com.qix.library.ota;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattService;
import android.os.Handler;
import android.os.Looper;
import com.qix.library.ota.interfaces.BleEventCallback;
import com.qix.library.ota.model.BleScanInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class BleEventCallbackManager extends BleEventCallback {
    private final ArrayList<BleEventCallback> mCallbacks = new ArrayList<>();
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    public class OnBleEventRunnable implements Runnable {
        private final BleEventCallbackImpl mImpl;

        public OnBleEventRunnable(BleEventCallbackImpl bleEventCallbackImpl) {
            this.mImpl = bleEventCallbackImpl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BleEventCallbackManager.this.mCallbacks.isEmpty() || this.mImpl == null) {
                return;
            }
            for (BleEventCallback bleEventCallback : new ArrayList(BleEventCallbackManager.this.mCallbacks)) {
                if (bleEventCallback != null) {
                    this.mImpl.onCallback(bleEventCallback);
                }
            }
        }
    }

    private void callbackBleEvent(BleEventCallbackImpl bleEventCallbackImpl) {
        if (bleEventCallbackImpl == null) {
            return;
        }
        OnBleEventRunnable onBleEventRunnable = new OnBleEventRunnable(bleEventCallbackImpl);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            onBleEventRunnable.run();
        } else {
            this.mHandler.post(onBleEventRunnable);
        }
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onAdapterChange(final boolean z10) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onAdapterChange(z10);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleConnection(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onBleConnection(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleDataBlockChanged(final BluetoothDevice bluetoothDevice, final int i10, final int i11) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onBleDataBlockChanged(bluetoothDevice, i10, i11);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleDataNotification(final BluetoothDevice bluetoothDevice, final UUID uuid, final UUID uuid2, final byte[] bArr) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onBleDataNotification(bluetoothDevice, uuid, uuid2, bArr);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleNotificationStatus(final BluetoothDevice bluetoothDevice, final UUID uuid, final UUID uuid2, final int i10) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onBleNotificationStatus(bluetoothDevice, uuid, uuid2, i10);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleServiceDiscovery(final BluetoothDevice bluetoothDevice, final int i10, final List<BluetoothGattService> list) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onBleServiceDiscovery(bluetoothDevice, i10, list);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onBleWriteStatus(final BluetoothDevice bluetoothDevice, final UUID uuid, final UUID uuid2, final byte[] bArr, final int i10) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onBleWriteStatus(bluetoothDevice, uuid, uuid2, bArr, i10);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onConnectionUpdated(final BluetoothDevice bluetoothDevice, final int i10, final int i11, final int i12, final int i13) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onConnectionUpdated(bluetoothDevice, i10, i11, i12, i13);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onDiscoveryBle(final BluetoothDevice bluetoothDevice, final BleScanInfo bleScanInfo) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onDiscoveryBle(bluetoothDevice, bleScanInfo);
            }
        });
    }

    @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
    public void onDiscoveryBleChange(final boolean z10) {
        callbackBleEvent(new BleEventCallbackImpl() { // from class: com.qix.library.ota.BleEventCallbackManager.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.qix.library.ota.BleEventCallbackManager.BleEventCallbackImpl
            public void onCallback(BleEventCallback bleEventCallback) {
                bleEventCallback.onDiscoveryBleChange(z10);
            }
        });
    }

    public void registerBleEventCallback(BleEventCallback bleEventCallback) {
        if (bleEventCallback == null || this.mCallbacks.contains(bleEventCallback)) {
            return;
        }
        this.mCallbacks.add(bleEventCallback);
    }

    public void release() {
        this.mCallbacks.clear();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void unregisterBleEventCallback(BleEventCallback bleEventCallback) {
        if (bleEventCallback == null || this.mCallbacks.isEmpty()) {
            return;
        }
        this.mCallbacks.remove(bleEventCallback);
    }

    public static abstract class BleEventCallbackImpl {
        public abstract void onCallback(BleEventCallback bleEventCallback);

        private BleEventCallbackImpl() {
        }
    }
}
