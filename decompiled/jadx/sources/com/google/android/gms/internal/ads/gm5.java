package com.google.android.gms.internal.ads;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class gm5 {

    /* JADX INFO: renamed from: a */
    public long f48418a;

    /* JADX INFO: renamed from: b */
    public float f48419b;

    /* JADX INFO: renamed from: c */
    public long f48420c;

    public gm5() {
        this.f48418a = -9223372036854775807L;
        this.f48419b = -3.4028235E38f;
        this.f48420c = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: a */
    public final gm5 m49788a(long j10) {
        this.f48418a = j10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final gm5 m49789b(float f10) {
        boolean z10 = true;
        if (f10 <= LlmConfig.TEMPERATURE_MIN && f10 != -3.4028235E38f) {
            z10 = false;
        }
        g64.m49630a(z10);
        this.f48419b = f10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final gm5 m49790c(long j10) {
        boolean z10 = true;
        if (j10 < 0) {
            if (j10 == -9223372036854775807L) {
                j10 = -9223372036854775807L;
            } else {
                z10 = false;
            }
        }
        g64.m49630a(z10);
        this.f48420c = j10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final hm5 m49791d() {
        return new hm5(this, null);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long m49792e() {
        return this.f48418a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float m49793f() {
        return this.f48419b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long m49794g() {
        return this.f48420c;
    }

    public /* synthetic */ gm5(hm5 hm5Var, byte[] bArr) {
        this.f48418a = hm5Var.f49353a;
        this.f48419b = hm5Var.f49354b;
        this.f48420c = hm5Var.f49355c;
    }
}
