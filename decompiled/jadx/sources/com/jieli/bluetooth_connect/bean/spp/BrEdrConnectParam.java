package com.jieli.bluetooth_connect.bean.spp;

import com.jieli.bluetooth_connect.bean.base.ConnectParam;

/* JADX INFO: loaded from: classes4.dex */
public class BrEdrConnectParam extends ConnectParam {
    private boolean isSupportA2DP;
    private boolean isSupportHFP;

    public BrEdrConnectParam(long j10) {
        super(2, j10);
        this.isSupportA2DP = true;
        this.isSupportHFP = true;
    }

    public BrEdrConnectParam cloneObj() {
        BrEdrConnectParam brEdrConnectParam = new BrEdrConnectParam();
        brEdrConnectParam.setTimeout(getTimeout());
        brEdrConnectParam.setSupportA2DP(this.isSupportA2DP).setSupportHFP(this.isSupportHFP);
        return brEdrConnectParam;
    }

    public boolean isSupportA2DP() {
        return this.isSupportA2DP;
    }

    public boolean isSupportHFP() {
        return this.isSupportHFP;
    }

    public BrEdrConnectParam setSupportA2DP(boolean z10) {
        this.isSupportA2DP = z10;
        return this;
    }

    public BrEdrConnectParam setSupportHFP(boolean z10) {
        this.isSupportHFP = z10;
        return this;
    }

    @Override // com.jieli.bluetooth_connect.bean.base.ConnectParam
    public String toString() {
        return "BrEdrConnectParam{timeout=" + this.timeout + ", isSupportA2DP=" + this.isSupportA2DP + ", isSupportHFP=" + this.isSupportHFP + '}';
    }

    public BrEdrConnectParam() {
        this(40000L);
    }
}
