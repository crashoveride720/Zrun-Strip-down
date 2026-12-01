package com.jieli.watchtool.tool.bluetooth;

import android.bluetooth.BluetoothDevice;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1014a0;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import com.jieli.watchtool.data.bean.DeviceConnectionData;
import com.jieli.watchtool.tool.watch.WatchManager;
import com.jieli.watchtool.util.AppUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothViewModel extends AbstractC1062w0 {
    private final BluetoothEventListener mBluetoothEventListener;
    protected final BluetoothHelper mBluetoothHelper;
    public final C1014a0<DeviceConnectionData> mConnectionDataMLD;
    private final OnWatchCallback mWatchCallback;
    protected final WatchManager mWatchManager;
    protected String tag = getClass().getSimpleName();

    public BluetoothViewModel() {
        BluetoothHelper bluetoothHelper = BluetoothHelper.getInstance();
        this.mBluetoothHelper = bluetoothHelper;
        WatchManager watchManager = WatchManager.getInstance();
        this.mWatchManager = watchManager;
        C1014a0<DeviceConnectionData> c1014a0 = new C1014a0<>();
        this.mConnectionDataMLD = c1014a0;
        BluetoothEventListener bluetoothEventListener = new BluetoothEventListener() { // from class: com.jieli.watchtool.tool.bluetooth.BluetoothViewModel.1
            @Override // com.jieli.watchtool.tool.bluetooth.BluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothViewModel.this.mConnectionDataMLD.setValue(new DeviceConnectionData(bluetoothDevice, AppUtil.convertWatchConnectStatus(i10)));
            }
        };
        this.mBluetoothEventListener = bluetoothEventListener;
        OnWatchCallback onWatchCallback = new OnWatchCallback() { // from class: com.jieli.watchtool.tool.bluetooth.BluetoothViewModel.2
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
                BluetoothViewModel.this.mConnectionDataMLD.setValue(new DeviceConnectionData(bluetoothDevice, 1));
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
            public void onWatchSystemInit(int i10) {
                if (i10 == 0) {
                    BluetoothViewModel bluetoothViewModel = BluetoothViewModel.this;
                    bluetoothViewModel.mConnectionDataMLD.setValue(new DeviceConnectionData(bluetoothViewModel.getConnectedDevice(), 1));
                }
            }
        };
        this.mWatchCallback = onWatchCallback;
        bluetoothHelper.addBluetoothEventListener(bluetoothEventListener);
        watchManager.registerOnWatchCallback(onWatchCallback);
        if (isConnected()) {
            c1014a0.setValue(new DeviceConnectionData(getConnectedDevice(), 1));
        }
    }

    public void destroy() {
        this.mBluetoothHelper.removeBluetoothEventListener(this.mBluetoothEventListener);
        this.mWatchManager.unregisterOnWatchCallback(this.mWatchCallback);
    }

    public BluetoothDevice getConnectedDevice() {
        return this.mWatchManager.getConnectedDevice();
    }

    public int getDeviceConnection(BluetoothDevice bluetoothDevice) {
        return this.mWatchManager.getBluetoothHelper().getConnectionStatus(bluetoothDevice);
    }

    public boolean isConnected() {
        return isConnectedDevice(getConnectedDevice());
    }

    public boolean isConnectedDevice(BluetoothDevice bluetoothDevice) {
        return this.mWatchManager.isDeviceConnected(bluetoothDevice);
    }
}
