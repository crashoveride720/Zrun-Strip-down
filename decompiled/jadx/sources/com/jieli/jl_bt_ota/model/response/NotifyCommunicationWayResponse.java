package com.jieli.jl_bt_ota.model.response;

import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyCommunicationWayResponse extends CommonResponse {
    private int flag;

    public int getFlag() {
        return this.flag;
    }

    public void setFlag(int i10) {
        this.flag = i10;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        return "NotifyCommunicationWayResponse{flag=" + this.flag + '}';
    }
}
