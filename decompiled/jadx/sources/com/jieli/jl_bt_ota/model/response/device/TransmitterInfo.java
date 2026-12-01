package com.jieli.jl_bt_ota.model.response.device;

import com.jieli.jl_bt_ota.interfaces.command.IDataOp;
import com.jieli.jl_bt_ota.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class TransmitterInfo implements IDataOp {
    private int emitterStatus;
    private boolean emitterSupport;

    public int getEmitterStatus() {
        return this.emitterStatus;
    }

    public boolean isEmitterSupport() {
        return this.emitterSupport;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        byte b10 = bArr[0];
        setEmitterSupport((b10 & 15) == 1).setEmitterStatus((b10 >> 4) & 15);
        return 1;
    }

    public TransmitterInfo setEmitterStatus(int i10) {
        this.emitterStatus = i10;
        return this;
    }

    public TransmitterInfo setEmitterSupport(boolean z10) {
        this.emitterSupport = z10;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.command.IDataOp
    public byte[] toData() {
        return new byte[]{CHexConver.intToByte(((this.emitterStatus << 4) | (this.emitterSupport ? 1 : 0)) == true ? 1 : 0)};
    }

    public String toString() {
        return "TransmitterInfo{emitterSupport=" + this.emitterSupport + ", emitterStatus=" + this.emitterStatus + '}';
    }
}
