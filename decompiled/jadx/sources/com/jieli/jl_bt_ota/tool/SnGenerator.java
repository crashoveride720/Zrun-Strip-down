package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class SnGenerator implements ICmdSnGenerator {

    /* JADX INFO: renamed from: b */
    private final Map<String, Integer> f64656b = new HashMap();

    /* JADX INFO: renamed from: a */
    private int f64655a = (new Random().nextInt(255) + 1) % 256;

    public synchronized int autoIncSN(BluetoothDevice bluetoothDevice) {
        int cmdSequence = getCmdSequence(bluetoothDevice);
        int i10 = 0;
        if (bluetoothDevice == null) {
            int i11 = cmdSequence + 1;
            this.f64655a = i11 < 256 ? i11 : 0;
            return cmdSequence;
        }
        int i12 = cmdSequence + 1;
        if (i12 < 256) {
            i10 = i12;
        }
        this.f64656b.put(bluetoothDevice.getAddress(), Integer.valueOf(i10));
        return cmdSequence;
    }

    public void destroy() {
        this.f64656b.clear();
    }

    public int getCmdSequence(BluetoothDevice bluetoothDevice) {
        Integer num;
        if (bluetoothDevice != null && (num = this.f64656b.get(bluetoothDevice.getAddress())) != null) {
            return num.intValue();
        }
        return this.f64655a;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator
    public int getRcspCmdSeq(BluetoothDevice bluetoothDevice) {
        return autoIncSN(bluetoothDevice);
    }

    public void removeCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || this.f64656b.isEmpty()) {
            return;
        }
        this.f64656b.remove(bluetoothDevice.getAddress());
    }
}
