package com.jieli.jl_rcsp.model.device.configuration.health;

import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class SportSetting extends LtvBean {
    private boolean isSupportCount;
    private boolean isSupportInDoor;
    private boolean isSupportOutDoor;
    private boolean isSupportRecord;

    public SportSetting(byte[] bArr) {
        super(254, bArr);
        parse(bArr);
    }

    public boolean isSupportCount() {
        return this.isSupportCount;
    }

    public boolean isSupportInDoor() {
        return this.isSupportInDoor;
    }

    public boolean isSupportOutDoor() {
        return this.isSupportOutDoor;
    }

    public boolean isSupportRecord() {
        return this.isSupportRecord;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        byte[] data;
        int i10 = super.parse(bArr);
        if (i10 <= 0) {
            return i10;
        }
        if (getType() != 254 || (data = getData()) == null || data.length == 0) {
            return 0;
        }
        this.isSupportRecord = CHexConver.checkBitValue(data[0], 0);
        this.isSupportCount = CHexConver.checkBitValue(data[0], 1);
        this.isSupportOutDoor = CHexConver.checkBitValue(data[0], 2);
        this.isSupportInDoor = CHexConver.checkBitValue(data[0], 3);
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean
    public String toString() {
        return "SportSetting{isSupportRecord=" + this.isSupportRecord + ", isSupportCount=" + this.isSupportCount + ", isSupportOutDoor=" + this.isSupportOutDoor + ", isSupportInDoor=" + this.isSupportInDoor + '}';
    }

    public SportSetting() {
        this(new byte[0]);
    }
}
