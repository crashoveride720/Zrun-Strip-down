package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class MaxOxygenUptake extends HealthData {
    private int value;

    public MaxOxygenUptake(int i10, byte b10, byte[] bArr) {
        super(7, b10, bArr, i10);
        parseMaxOxygenUptakeData(i10, b10, bArr);
    }

    private void parseMaxOxygenUptakeData(int i10, byte b10, byte[] bArr) {
        if (i10 != 0) {
            JL_Log.m62987e("MaxOxygenUptake", "parseMaxOxygenUptakeData", "no support version : " + i10);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i11 = 0;
        for (int i12 = 0; i12 < booleanArrayBig.length; i12++) {
            if (booleanArrayBig[i12] == 1 && i12 == 0) {
                this.value = CHexConver.byteToInt(bArr[i11]);
                i11++;
            }
        }
    }

    public int getValue() {
        return this.value;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "MaxOxygenUptake{value=" + this.value + "} " + super.toString();
    }
}
