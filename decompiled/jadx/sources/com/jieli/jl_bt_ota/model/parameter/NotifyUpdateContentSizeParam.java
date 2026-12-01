package com.jieli.jl_bt_ota.model.parameter;

import com.jieli.jl_bt_ota.model.base.BaseParameter;
import com.jieli.jl_bt_ota.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyUpdateContentSizeParam extends BaseParameter {
    private int contentSize;
    private int currentProgress = 0;

    public NotifyUpdateContentSizeParam(int i10) {
        this.contentSize = i10;
    }

    public int getContentSize() {
        return this.contentSize;
    }

    public int getCurrentProgress() {
        return this.currentProgress;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter, com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        int i10 = this.currentProgress;
        int i11 = this.contentSize;
        if (i10 <= 0) {
            return CHexConver.intToBigBytes(i11);
        }
        byte[] bArr = new byte[8];
        byte[] bArrIntToBigBytes = CHexConver.intToBigBytes(i11);
        byte[] bArrIntToBigBytes2 = CHexConver.intToBigBytes(this.currentProgress);
        System.arraycopy(bArrIntToBigBytes, 0, bArr, 0, bArrIntToBigBytes.length);
        System.arraycopy(bArrIntToBigBytes2, 0, bArr, bArrIntToBigBytes.length, bArrIntToBigBytes2.length);
        return bArr;
    }

    public NotifyUpdateContentSizeParam setContentSize(int i10) {
        this.contentSize = i10;
        return this;
    }

    public NotifyUpdateContentSizeParam setCurrentProgress(int i10) {
        this.currentProgress = i10;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter
    public String toString() {
        return "NotifyUpdateContentSizeParam{contentSize=" + this.contentSize + ", currentProgress=" + this.currentProgress + "} ";
    }
}
