package com.jieli.jl_rcsp.model.device.configuration.health;

import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class AltitudeSetting extends LtvBean {
    private boolean isOn;

    public AltitudeSetting(byte[] bArr) {
        super(3, bArr);
        parse(bArr);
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
        if (getType() != 3 || (data = getData()) == null || data.length == 0) {
            return 0;
        }
        this.isOn = CHexConver.checkBitValue(data[0], 0);
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean
    public String toString() {
        return "AltitudeSetting{isOn=" + this.isOn + '}';
    }

    public AltitudeSetting() {
        this(new byte[0]);
    }
}
