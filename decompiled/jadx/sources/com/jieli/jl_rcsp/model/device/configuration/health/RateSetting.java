package com.jieli.jl_rcsp.model.device.configuration.health;

import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class RateSetting extends LtvBean {
    private boolean isEnableContinuousTest;
    private boolean isOn;

    public RateSetting(byte[] bArr) {
        super(1, bArr);
        parse(bArr);
    }

    public boolean isEnableContinuousTest() {
        return this.isEnableContinuousTest;
    }

    public boolean isOn() {
        return this.isOn;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        byte[] data;
        int i10 = super.parse(bArr);
        if (i10 <= 0) {
            return i10;
        }
        if (getType() != 1 || (data = getData()) == null || data.length == 0) {
            return 0;
        }
        this.isOn = CHexConver.checkBitValue(data[0], 0);
        this.isEnableContinuousTest = CHexConver.checkBitValue(data[0], 1);
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean
    public String toString() {
        return "RateSetting{isOn=" + this.isOn + ", isEnableContinuousTest=" + this.isEnableContinuousTest + '}';
    }

    public RateSetting() {
        this(new byte[0]);
    }
}
