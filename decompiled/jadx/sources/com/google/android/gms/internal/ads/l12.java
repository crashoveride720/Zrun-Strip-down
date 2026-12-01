package com.google.android.gms.internal.ads;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class l12 {

    /* JADX INFO: renamed from: a */
    public final int f51778a = 0;

    public l12(int i10, float f10) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l12.class == obj.getClass()) {
            if (Float.compare(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(LlmConfig.TEMPERATURE_MIN) + 16337;
    }
}
