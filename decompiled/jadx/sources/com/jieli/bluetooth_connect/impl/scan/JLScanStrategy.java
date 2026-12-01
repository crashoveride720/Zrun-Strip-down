package com.jieli.bluetooth_connect.impl.scan;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class JLScanStrategy extends ScanStrategy {
    protected final List<ScanStrategy> mStrategies;
    protected final ScanStrategy.Param param;

    public JLScanStrategy(ScanStrategy.Param param) {
        super(-1);
        ArrayList arrayList = new ArrayList();
        this.mStrategies = arrayList;
        this.param = param;
        arrayList.add(new OtaScanStrategy(param.getOtaFlag()));
        arrayList.add(new HashScanStrategy());
        arrayList.add(new FlagScanStrategy(param.getFlag()));
    }

    public ScanStrategy.Param getParam() {
        return this.param;
    }

    @Override // com.jieli.bluetooth_connect.impl.scan.ScanStrategy
    public BleScanMessage parseData(BluetoothDevice bluetoothDevice, byte[] bArr, int i10, boolean z10) {
        Iterator<ScanStrategy> it = this.mStrategies.iterator();
        while (it.hasNext()) {
            BleScanMessage data = it.next().parseData(bluetoothDevice, bArr, i10, z10);
            if (data != null) {
                return data;
            }
        }
        return null;
    }

    public JLScanStrategy() {
        this(new ScanStrategy.Param());
    }
}
