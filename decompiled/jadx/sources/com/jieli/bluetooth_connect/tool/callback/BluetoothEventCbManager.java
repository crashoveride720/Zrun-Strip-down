package com.jieli.bluetooth_connect.tool.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import android.os.ParcelUuid;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothEventCbManager extends BaseCbManager<IBluetoothEventCallback> implements IBluetoothEventCallback {
    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(IBluetoothEventCallback iBluetoothEventCallback) {
        return super.addListener(iBluetoothEventCallback);
    }

    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void destroy() {
        super.destroy();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onA2dpStatus(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.w
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onA2dpStatus(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onAdapterStatus(final boolean z10, final boolean z11) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.c0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onAdapterStatus(z10, z11);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleConnection(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.d0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBleConnection(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleDataBlockChanged(final BluetoothDevice bluetoothDevice, final int i10, final int i11) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.m0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBleDataBlockChanged(bluetoothDevice, i10, i11);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleDataNotification(final BluetoothDevice bluetoothDevice, final UUID uuid, final UUID uuid2, final byte[] bArr) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.e0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBleDataNotification(bluetoothDevice, uuid, uuid2, bArr);
            }
        }, BluetoothConstant.IS_CALLBACK_IN_MAIN);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleNotificationStatus(final BluetoothDevice bluetoothDevice, final UUID uuid, final UUID uuid2, final boolean z10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.y
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBleNotificationStatus(bluetoothDevice, uuid, uuid2, z10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleServiceDiscovery(final BluetoothDevice bluetoothDevice, final int i10, final List<BluetoothGattService> list) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.f0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBleServiceDiscovery(bluetoothDevice, i10, list);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleWriteStatus(final BluetoothDevice bluetoothDevice, final UUID uuid, final UUID uuid2, final byte[] bArr, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.o0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBleWriteStatus(bluetoothDevice, uuid, uuid2, bArr, i10);
            }
        }, BluetoothConstant.IS_CALLBACK_IN_MAIN);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBondStatus(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.j0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBondStatus(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBtDeviceConnectStatus(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.a0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onBtDeviceConnectStatus(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onConnection(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.g0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onConnection(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onConnectionUpdated(final BluetoothGatt bluetoothGatt, final int i10, final int i11, final int i12, final int i13) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.r0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onConnectionUpdated(bluetoothGatt, i10, i11, i12, i13);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onDeviceUuidsDiscovery(final BluetoothDevice bluetoothDevice, final ParcelUuid[] parcelUuidArr) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.b0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onDeviceUuidsDiscovery(bluetoothDevice, parcelUuidArr);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onDiscovery(final BluetoothDevice bluetoothDevice, final BleScanMessage bleScanMessage) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.z
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onDiscovery(bluetoothDevice, bleScanMessage);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onDiscoveryStatus(final boolean z10, final boolean z11) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.x
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onDiscoveryStatus(z10, z11);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onError(final ErrorInfo errorInfo) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.h0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onError(errorInfo);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onHfpStatus(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.i0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onHfpStatus(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onHistoryRecordChange(final int i10, final HistoryRecord historyRecord) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.p0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onHistoryRecordChange(i10, historyRecord);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onShowDialog(final BluetoothDevice bluetoothDevice, final BleScanMessage bleScanMessage) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.l0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onShowDialog(bluetoothDevice, bleScanMessage);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onSppDataNotification(final BluetoothDevice bluetoothDevice, final UUID uuid, final byte[] bArr) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.q0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onSppDataNotification(bluetoothDevice, uuid, bArr);
            }
        }, BluetoothConstant.IS_CALLBACK_IN_MAIN);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onSppStatus(final BluetoothDevice bluetoothDevice, final int i10) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.n0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onSppStatus(bluetoothDevice, i10);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onSwitchConnectedDevice(final BluetoothDevice bluetoothDevice) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.k0
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((IBluetoothEventCallback) obj).onSwitchConnectedDevice(bluetoothDevice);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(IBluetoothEventCallback iBluetoothEventCallback) {
        return super.removeListener(iBluetoothEventCallback);
    }
}
