package com.jieli.jl_filebrowse.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_filebrowse.bean.FileChangeInfo;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface OnFileBrowseCallback {
    void OnFlayCallback(boolean z10);

    void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i10);

    void onFileDataReceive(byte[] bArr);

    void onFileReadFailed(int i10);

    void onFileReadStart();

    void onFileReadStop(boolean z10);

    void onFileStructureChange(FileChangeInfo fileChangeInfo);

    void onSdCardChange(List<SDCardBean> list);
}
