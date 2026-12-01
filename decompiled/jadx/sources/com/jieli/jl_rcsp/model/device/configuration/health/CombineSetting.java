package com.jieli.jl_rcsp.model.device.configuration.health;

import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class CombineSetting extends LtvBean {
    private boolean isSupportAutoPressureDetection;
    private boolean isSupportFallDetection;
    private boolean isSupportHealthMonitoring;
    private boolean isSupportPersonalInfo;
    private boolean isSupportSedentaryReminder;
    private boolean isSupportSensorSettings;
    private boolean isSupportSleepDetection;
    private boolean isSupportSportRateReminder;

    public CombineSetting(byte[] bArr) {
        super(255, bArr);
        parse(bArr);
    }

    public boolean isSupportAutoPressureDetection() {
        return this.isSupportAutoPressureDetection;
    }

    public boolean isSupportFallDetection() {
        return this.isSupportFallDetection;
    }

    public boolean isSupportHealthMonitoring() {
        return this.isSupportHealthMonitoring;
    }

    public boolean isSupportPersonalInfo() {
        return this.isSupportPersonalInfo;
    }

    public boolean isSupportSedentaryReminder() {
        return this.isSupportSedentaryReminder;
    }

    public boolean isSupportSensorSettings() {
        return this.isSupportSensorSettings;
    }

    public boolean isSupportSleepDetection() {
        return this.isSupportSleepDetection;
    }

    public boolean isSupportSportRateReminder() {
        return this.isSupportSportRateReminder;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        byte[] data;
        int i10 = super.parse(bArr);
        if (i10 <= 0) {
            return i10;
        }
        if (getType() != 255 || (data = getData()) == null || data.length == 0) {
            return 0;
        }
        this.isSupportHealthMonitoring = CHexConver.checkBitValue(data[0], 0);
        this.isSupportPersonalInfo = CHexConver.checkBitValue(data[0], 1);
        this.isSupportSleepDetection = CHexConver.checkBitValue(data[0], 2);
        this.isSupportSedentaryReminder = CHexConver.checkBitValue(data[0], 3);
        this.isSupportSportRateReminder = CHexConver.checkBitValue(data[0], 4);
        this.isSupportAutoPressureDetection = CHexConver.checkBitValue(data[0], 5);
        this.isSupportFallDetection = CHexConver.checkBitValue(data[0], 6);
        this.isSupportSensorSettings = CHexConver.checkBitValue(data[0], 7);
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.LtvBean
    public String toString() {
        return "CombineSetting{isSupportHealthMonitoring=" + this.isSupportHealthMonitoring + ", isSupportPersonalInfo=" + this.isSupportPersonalInfo + ", isSupportSleepDetection=" + this.isSupportSleepDetection + ", isSupportSedentaryReminder=" + this.isSupportSedentaryReminder + ", isSupportSportRateReminder=" + this.isSupportSportRateReminder + ", isSupportAutoPressureDetection=" + this.isSupportAutoPressureDetection + ", isSupportFallDetection=" + this.isSupportFallDetection + ", isSupportSensorSettings=" + this.isSupportSensorSettings + '}';
    }

    public CombineSetting() {
        this(new byte[0]);
    }
}
