package com.google.android.gms.internal.ads;

import android.view.Surface;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.s3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9438s3 {
    /* JADX INFO: renamed from: a */
    public static void m55425a(Surface surface, float f10) {
        try {
            surface.setFrameRate(f10, f10 == LlmConfig.TEMPERATURE_MIN ? 0 : 1);
        } catch (IllegalStateException e10) {
            t82.m56038f("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
        }
    }
}
