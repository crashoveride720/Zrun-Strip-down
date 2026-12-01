package com.jieli.bluetooth_connect.impl.scan;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MixScanStrategy extends ScanStrategy {
    private final List<ScanStrategy> mStrategies;
    private final ScanStrategy.Param param;

    public MixScanStrategy(int i10, ScanStrategy.Param param) {
        super(i10);
        ArrayList arrayList = new ArrayList();
        this.mStrategies = arrayList;
        this.param = param;
        if (i10 == -1) {
            arrayList.add(new JLScanStrategy(param));
            return;
        }
        if (i10 == 0) {
            arrayList.add(new NoneScanStrategy());
            return;
        }
        if (hasScanStrategy(i10, 4)) {
            arrayList.add(new OtaScanStrategy(param.getOtaFlag()));
        }
        if (hasScanStrategy(i10, 2)) {
            arrayList.add(new HashScanStrategy());
        }
        if (hasScanStrategy(i10, 1)) {
            arrayList.add(new FlagScanStrategy(param.getFlag()));
        }
        if (hasScanStrategy(i10, 8)) {
            arrayList.add(new ClassicScanStrategy(param));
        }
    }

    private boolean hasScanStrategy(int i10, int i11) {
        return (i10 & i11) == i11;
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

    public MixScanStrategy(int i10) {
        this(i10, new ScanStrategy.Param());
    }
}
