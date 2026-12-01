package com.google.android.gms.internal.ads;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fl */
/* JADX INFO: loaded from: classes4.dex */
public final class C8972fl {

    /* JADX INFO: renamed from: d */
    public static final C8972fl f47643d = new C8972fl(1.0f, 1.0f);

    /* JADX INFO: renamed from: a */
    public final float f47644a;

    /* JADX INFO: renamed from: b */
    public final float f47645b;

    /* JADX INFO: renamed from: c */
    public final int f47646c;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C8972fl(float f10, float f11) {
        g64.m49630a(f10 > LlmConfig.TEMPERATURE_MIN);
        g64.m49630a(f11 > LlmConfig.TEMPERATURE_MIN);
        this.f47644a = f10;
        this.f47645b = f11;
        this.f47646c = Math.round(f10 * 1000.0f);
    }

    /* JADX INFO: renamed from: a */
    public final long m49361a(long j10) {
        return j10 * ((long) this.f47646c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8972fl.class == obj.getClass()) {
            C8972fl c8972fl = (C8972fl) obj;
            if (this.f47644a == c8972fl.f47644a && this.f47645b == c8972fl.f47645b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.floatToRawIntBits(this.f47644a) + 527) * 31) + Float.floatToRawIntBits(this.f47645b);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f47644a), Float.valueOf(this.f47645b)};
        String str = m93.f52494a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
