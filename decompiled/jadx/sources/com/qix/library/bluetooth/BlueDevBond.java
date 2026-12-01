package com.qix.library.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class BlueDevBond {
    private static BlueDevBond instance;
    private Context context;
    private BluetoothDevice targetDevice;
    private final BroadcastReceiver bondReceiver = new BroadcastReceiver() { // from class: com.qix.library.bluetooth.BlueDevBond.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.device.action.BOND_STATE_CHANGED".equals(intent.getAction())) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                if (bluetoothDevice == null || !bluetoothDevice.equals(BlueDevBond.this.targetDevice)) {
                    return;
                }
                if (intExtra == 10) {
                    context.unregisterReceiver(BlueDevBond.this.bondReceiver);
                } else {
                    if (intExtra != 12) {
                        return;
                    }
                    context.unregisterReceiver(BlueDevBond.this.bondReceiver);
                }
            }
        }
    };
    private BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

    private BlueDevBond(Context context) {
        this.context = context;
    }

    public static BlueDevBond getInstance(Context context) {
        if (instance == null) {
            instance = new BlueDevBond(context.getApplicationContext());
        }
        return instance;
    }

    public void checkAndPairDevice(String str) {
        if (isBluetoothSupported() && isBluetoothEnabled()) {
            Iterator<BluetoothDevice> it = this.bluetoothAdapter.getBondedDevices().iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(str)) {
                    return;
                }
            }
            BluetoothDevice remoteDevice = this.bluetoothAdapter.getRemoteDevice(str);
            this.targetDevice = remoteDevice;
            if (remoteDevice == null || !remoteDevice.createBond()) {
                return;
            }
            this.context.registerReceiver(this.bondReceiver, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
        }
    }

    public boolean isBluetoothEnabled() {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public boolean isBluetoothSupported() {
        return this.bluetoothAdapter != null;
    }
}
