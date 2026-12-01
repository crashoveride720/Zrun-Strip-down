package com.jieli.jl_rcsp.tool.datahandles;

import com.jieli.jl_rcsp.model.ReceivedDataInfo;
import com.jieli.jl_rcsp.model.SendDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface DataHandler {
    void addRecvData(ReceivedDataInfo receivedDataInfo);

    void addSendData(SendDataInfo sendDataInfo);

    void release();
}
