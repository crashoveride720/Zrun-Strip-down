package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
class BasicFunction {
    protected final DeviceStatusManager mDeviceStatusManager;
    protected final RcspOpImpl mRcspOp;
    protected final String tag;

    public BasicFunction(RcspOpImpl rcspOpImpl) throws RuntimeException {
        String simpleName = getClass().getSimpleName();
        this.tag = simpleName;
        if (rcspOpImpl == null) {
            C3552j.m15396a("RcspOpImpl can not be null.");
            throw null;
        }
        this.mRcspOp = rcspOpImpl;
        this.mDeviceStatusManager = DeviceStatusManager.getInstance();
        JL_Log.m62990i(simpleName, "init", "clazz : " + this);
    }

    public void destroy() {
        JL_Log.m62990i(this.tag, "destroy", "clazz : " + this);
    }

    public RcspOpImpl getRcspOp() {
        return this.mRcspOp;
    }

    public boolean isFunctionWorking(BluetoothDevice bluetoothDevice, int i10) {
        return this.mDeviceStatusManager.isFunctionWorking(bluetoothDevice, i10);
    }

    public void updateFunctionState(BluetoothDevice bluetoothDevice, int i10, boolean z10) {
        this.mDeviceStatusManager.updateFunctionState(bluetoothDevice, i10, z10);
    }
}
