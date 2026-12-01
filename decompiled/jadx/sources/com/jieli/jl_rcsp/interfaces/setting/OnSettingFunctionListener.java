package com.jieli.jl_rcsp.interfaces.setting;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.device.settings.SettingData;
import com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction;

/* JADX INFO: loaded from: classes4.dex */
public interface OnSettingFunctionListener {
    void onSettingData(BluetoothDevice bluetoothDevice, SettingData settingData);

    void onSettingFunction(BluetoothDevice bluetoothDevice, SettingFunction settingFunction);
}
