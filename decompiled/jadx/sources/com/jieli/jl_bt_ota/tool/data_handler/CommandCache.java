package com.jieli.jl_bt_ota.tool.data_handler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_rcsp.model.device.settings.p258v0.DeviceState;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class CommandCache {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, CommandBase> f64708a = new HashMap<>();

    public static String getCacheCommandKey(String str, int i10, int i11) {
        return CommonUtil.formatString("%s-%s-%s", str, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public CommandBase getCommand(BluetoothDevice bluetoothDevice, int i10, int i11) {
        return this.f64708a.get(getCacheCommandKey(bluetoothDevice, i10, i11));
    }

    public void putCommandBase(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase != null) {
            if (commandBase.getType() == 2 || commandBase.getType() == 3) {
                this.f64708a.put(getCacheCommandKey(bluetoothDevice, commandBase.getId(), commandBase.getOpCodeSn()), commandBase);
            }
        }
    }

    public void release() {
        this.f64708a.clear();
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket != null) {
            removeCommandBase(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        }
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, int i10, int i11) {
        this.f64708a.remove(getCacheCommandKey(bluetoothDevice, i10, i11));
    }

    public static String getCacheCommandKey(BluetoothDevice bluetoothDevice, int i10, int i11) {
        return getCacheCommandKey(bluetoothDevice == null ? DeviceState.INVALID_ADDRESS : bluetoothDevice.getAddress(), i10, i11);
    }
}
