package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class HeartRate extends HealthData {
    private static final int DATA_INTERVAL = 1;
    private int maxValue;
    private int realTimeValue;
    private int restingValue;
    private int singleTestValue;

    public HeartRate(int i10, byte b10, byte[] bArr) {
        super(0, b10, bArr, i10);
        parseHeartRateData(i10, b10, bArr);
    }

    private int getValueFromData(int i10, byte[] bArr) {
        if (bArr == null || i10 + 1 > bArr.length) {
            return 0;
        }
        return CHexConver.byteToInt(bArr[i10]);
    }

    private void parseHeartRateData(int i10, byte b10, byte[] bArr) {
        if (i10 != 0) {
            JL_Log.m62987e("HeartRate", "parseHeartRateData", "no support version : " + i10);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i11 = 0;
        for (int i12 = 0; i12 < booleanArrayBig.length; i12++) {
            if (booleanArrayBig[i12] == 1) {
                if (i12 == 0) {
                    this.realTimeValue = getValueFromData(i11, bArr);
                } else if (i12 == 1) {
                    this.restingValue = getValueFromData(i11, bArr);
                } else if (i12 == 2) {
                    this.maxValue = getValueFromData(i11, bArr);
                } else if (i12 == 3) {
                    this.singleTestValue = getValueFromData(i11, bArr);
                }
                i11++;
            }
        }
    }

    public int getMaxValue() {
        return this.maxValue;
    }

    public int getRealTimeValue() {
        return this.realTimeValue;
    }

    public int getRestingValue() {
        return this.restingValue;
    }

    public int getSingleTestValue() {
        return this.singleTestValue;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "HeartRate{realTimeValue=" + this.realTimeValue + ", restingValue=" + this.restingValue + ", maxValue=" + this.maxValue + ", singleTestValue=" + this.singleTestValue + "} " + super.toString();
    }
}
