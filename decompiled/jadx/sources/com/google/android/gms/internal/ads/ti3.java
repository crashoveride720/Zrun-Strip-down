package com.google.android.gms.internal.ads;

import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class ti3 {
    /* JADX INFO: renamed from: a */
    public static String m56151a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == LlmConfig.TEMPERATURE_MIN) {
            return "viewAlphaZero";
        }
        return null;
    }
}
