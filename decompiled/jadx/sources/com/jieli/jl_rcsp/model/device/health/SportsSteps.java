package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class SportsSteps extends HealthData {
    private int calorie;
    private int distance;
    private int stepNum;

    public SportsSteps(int i10, byte b10, byte[] bArr) {
        super(3, b10, bArr, i10);
        parseSportsStepsData(i10, b10, bArr);
    }

    private int getValueFromData(int i10, int i11, byte[] bArr) {
        if (bArr == null || i10 + i11 > bArr.length) {
            return 0;
        }
        return CHexConver.bytesToInt(bArr, i10, i11);
    }

    private void parseSportsStepsData(int i10, byte b10, byte[] bArr) {
        if (i10 != 0) {
            JL_Log.m62987e("SportsSteps", "parseSportsStepsData", "no support version : " + i10);
            return;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(b10);
        int i11 = 0;
        for (int i12 = 0; i12 < booleanArrayBig.length; i12++) {
            if (booleanArrayBig[i12] == 1) {
                if (i12 != 0) {
                    if (i12 == 1) {
                        this.distance = getValueFromData(i11, 2, bArr);
                    } else if (i12 == 2) {
                        this.calorie = getValueFromData(i11, 2, bArr);
                    }
                    i11 += 2;
                } else {
                    this.stepNum = getValueFromData(i11, 4, bArr);
                    i11 += 4;
                }
            }
        }
    }

    public int getCalorie() {
        return this.calorie;
    }

    public int getDistance() {
        return this.distance;
    }

    public int getStepNum() {
        return this.stepNum;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.HealthData
    public String toString() {
        return "SportsSteps{stepNum=" + this.stepNum + ", distance=" + this.distance + ", calorie=" + this.calorie + "} " + super.toString();
    }
}
