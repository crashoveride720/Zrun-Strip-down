package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.bluetooth.CmdSnGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class SnGenerator implements CmdSnGenerator {

    /* JADX INFO: renamed from: b */
    public final Map<String, Integer> f65297b = new HashMap();

    /* JADX INFO: renamed from: a */
    public int f65296a = (new Random().nextInt(255) + 1) % 256;

    public synchronized int autoIncSN(BluetoothDevice bluetoothDevice) {
        int cmdSequence = getCmdSequence(bluetoothDevice);
        int i10 = 0;
        if (bluetoothDevice == null) {
            int i11 = cmdSequence + 1;
            this.f65296a = i11 < 256 ? i11 : 0;
            return cmdSequence;
        }
        int i12 = cmdSequence + 1;
        if (i12 < 256) {
            i10 = i12;
        }
        this.f65297b.put(bluetoothDevice.getAddress(), Integer.valueOf(i10));
        return cmdSequence;
    }

    public void destroy() {
        this.f65297b.clear();
    }

    public int getCmdSequence(BluetoothDevice bluetoothDevice) {
        Integer num;
        if (bluetoothDevice != null && (num = this.f65297b.get(bluetoothDevice.getAddress())) != null) {
            return num.intValue();
        }
        return this.f65296a;
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.CmdSnGenerator
    public int getRcspCmdSeq(BluetoothDevice bluetoothDevice) {
        return autoIncSN(bluetoothDevice);
    }

    public void removeCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || this.f65297b.isEmpty()) {
            return;
        }
        this.f65297b.remove(bluetoothDevice.getAddress());
    }
}
