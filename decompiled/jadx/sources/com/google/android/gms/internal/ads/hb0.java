package com.google.android.gms.internal.ads;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class hb0 {

    /* JADX INFO: renamed from: a */
    public boolean f49189a = false;

    /* JADX INFO: renamed from: b */
    public boolean f49190b = false;

    /* JADX INFO: renamed from: c */
    public float f49191c = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f49192d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final synchronized void m50283a(boolean z10) {
        this.f49189a = z10;
        this.f49192d.set(true);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m50284b(boolean z10, float f10) {
        this.f49190b = z10;
        this.f49191c = f10;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m50285c(boolean z10) {
        if (!this.f49192d.get()) {
            return z10;
        }
        return this.f49189a;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m50286d() {
        return this.f49190b;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized float m50287e() {
        return this.f49191c;
    }
}
