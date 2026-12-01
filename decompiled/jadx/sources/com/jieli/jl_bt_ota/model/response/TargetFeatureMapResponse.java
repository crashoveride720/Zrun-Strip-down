package com.jieli.jl_bt_ota.model.response;

import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: loaded from: classes4.dex */
public class TargetFeatureMapResponse extends CommonResponse {
    private int mask;

    public TargetFeatureMapResponse(int i10) {
        setMask(i10);
    }

    public int getMask() {
        return this.mask;
    }

    public void setMask(int i10) {
        this.mask = i10;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        return "TargetFeatureMapResponse{mask=" + this.mask + '}';
    }

    public TargetFeatureMapResponse() {
        this(0);
    }
}
