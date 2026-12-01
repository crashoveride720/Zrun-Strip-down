package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class OxygenSaturation extends HealthData {
    private static final int DATA_INTERVAL = 1;
    private int maxValue;
    private int minValue;
    private int percent;
    private int singleTestValue;

    public OxygenSaturation(int i10, byte b10, byte[] bArr) {
        super(5, b10, bArr, i10);
        parseOxygenSaturationData(i10, b10, bArr);
    }

    private int getValueFromData(int i10, byte[] bArr) {
        if (bArr == null || i10 + 1 > bArr.length) {
            return 0;
        }
        return CHexConver.byteToInt(bArr[i10]);
    }

    private void parseOxygenSaturationData(int i10, byte b10, byte[] bArr) {
        if (i10 != 0) {
            JL_Log.m62987e("OxygenSaturation", "parseOxygenSaturationData", "no support version : " + i10);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i11 = 0;
        for (int i12 = 0; i12 < booleanArrayBig.length; i12++) {
            if (booleanArrayBig[i12] == 1) {
                if (i12 == 0) {
                    this.percent = getValueFromData(i11, bArr);
                } else if (i12 == 1) {
                    this.maxValue = getValueFromData(i11, bArr);
                } else if (i12 == 2) {
                    this.minValue = getValueFromData(i11, bArr);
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

    public int getMinValue() {
        return this.minValue;
    }

    public int getPercent() {
        return this.percent;
    }

    public int getSingleTestValue() {
        return this.singleTestValue;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "OxygenSaturation{percent=" + this.percent + ", maxValue=" + this.maxValue + ", minValue=" + this.minValue + ", singleTestValue=" + this.singleTestValue + "} " + super.toString();
    }
}
