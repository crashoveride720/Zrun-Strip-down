package com.jieli.jl_filebrowse.interfaces;

import com.jieli.jl_filebrowse.bean.PathData;

/* JADX INFO: loaded from: classes4.dex */
public interface FileBrowseOperator {
    boolean dataHasPacket();

    void deleteFile(int i10, byte b10, int i11, boolean z10, boolean z11, OperatCallback operatCallback);

    void formatDevice(int i10, OperatCallback operatCallback);

    void sendPathDataCmd(PathData pathData, byte[] bArr, OperatCallback operatCallback);
}
