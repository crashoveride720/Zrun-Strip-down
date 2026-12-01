package com.baidu.p055ar;

import android.content.Context;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.kt */
/* JADX INFO: loaded from: classes.dex */
public class C3278kt {

    /* JADX INFO: renamed from: Du */
    public static int f15573Du = 1280;

    /* JADX INFO: renamed from: Dv */
    public static int f15574Dv = 720;

    /* JADX INFO: renamed from: a */
    public static float m14530a(Context context, float f10) {
        return (m14531w(context) * f10) + 0.5f;
    }

    public static boolean isScreenOrientationLandscape(Context context) {
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: w */
    public static float m14531w(Context context) {
        return context != null ? context.getResources().getDisplayMetrics().density : LlmConfig.TEMPERATURE_MIN;
    }
}
