package com.jieli.jl_rcsp.model.device.configuration.health;

import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class GSensorSetting extends LtvBean {
    private boolean isEnableSportStep;
    private boolean isOn;

    public GSensorSetting(byte[] bArr) {
        super(0, bArr);
        parse(bArr);
    }

    public boolean isEnableSportStep() {
        return this.isEnableSportStep;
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
        if (getType() != 0 || (data = getData()) == null || data.length == 0) {
            return 0;
        }
        this.isOn = CHexConver.checkBitValue(data[0], 0);
        this.isEnableSportStep = CHexConver.checkBitValue(data[0], 1);
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean
    public String toString() {
        return "GSensorSetting{isOn=" + this.isOn + ", isEnableSportStep=" + this.isEnableSportStep + '}';
    }

    public GSensorSetting() {
        this(new byte[0]);
    }
}
