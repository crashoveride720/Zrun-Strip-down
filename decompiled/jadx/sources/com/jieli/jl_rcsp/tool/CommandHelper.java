package com.jieli.jl_rcsp.tool;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class CommandHelper {

    /* JADX INFO: renamed from: b */
    public static volatile CommandHelper f65280b;

    /* JADX INFO: renamed from: a */
    public final HashMap<String, CommandBase> f65281a = new HashMap<>();

    @SuppressLint({"UseSparseArrays"})
    public CommandHelper() {
    }

    public static String getCacheCommandKey(BluetoothDevice bluetoothDevice, int i10, int i11) {
        String str;
        if (bluetoothDevice != null) {
            str = bluetoothDevice.getAddress() + "-";
        } else {
            str = "";
        }
        String str2 = str + String.valueOf(i10);
        if (i11 < 0) {
            return str2;
        }
        return str2 + "-" + i11;
    }

    public static CommandHelper getInstance() {
        if (f65280b == null) {
            synchronized (CommandHelper.class) {
                try {
                    if (f65280b == null) {
                        f65280b = new CommandHelper();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f65280b;
    }

    public CommandBase getCommand(BluetoothDevice bluetoothDevice, int i10, int i11) {
        return this.f65281a.get(getCacheCommandKey(bluetoothDevice, i10, i11));
    }

    public void putCommandBase(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase != null) {
            if (commandBase.getType() == 2 || commandBase.getType() == 3) {
                this.f65281a.put(getCacheCommandKey(bluetoothDevice, commandBase.getId(), commandBase.getOpCodeSn()), commandBase);
            }
        }
    }

    public void release() {
        this.f65281a.clear();
        f65280b = null;
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket != null) {
            removeCommandBase(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        }
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, int i10, int i11) {
        this.f65281a.remove(getCacheCommandKey(bluetoothDevice, i10, i11));
    }
}
