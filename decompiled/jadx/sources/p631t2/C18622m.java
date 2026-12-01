package p631t2;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: t2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C18622m implements InterfaceC18631q0 {

    /* JADX INFO: renamed from: a */
    public final float f94471a;

    /* JADX INFO: renamed from: b */
    public final double f94472b;

    /* JADX INFO: renamed from: c */
    public final int f94473c;

    /* JADX INFO: renamed from: d */
    public final long f94474d;

    /* JADX INFO: renamed from: e */
    public final long f94475e;

    /* JADX INFO: renamed from: f */
    public int f94476f;

    public C18622m(long j10, long j11, float f10) {
        boolean z10 = false;
        C18598a.m90012a(j11 > 0);
        C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN);
        if (0 <= j10 && j10 < j11) {
            z10 = true;
        }
        C18598a.m90012a(z10);
        this.f94474d = j10;
        this.f94475e = j11;
        this.f94471a = f10;
        this.f94473c = Math.max(Math.round(((j11 - j10) / 1000000.0f) * f10), 1);
        this.f94472b = 1000000.0f / f10;
    }

    @Override // p631t2.InterfaceC18631q0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C18622m mo90185a() {
        return new C18622m(this.f94474d, this.f94475e, this.f94471a);
    }

    /* JADX INFO: renamed from: c */
    public final long m90187c(int i10) {
        long jRound = this.f94474d + Math.round(this.f94472b * ((double) i10));
        C18598a.m90018g(jRound >= 0);
        return jRound;
    }

    @Override // p631t2.InterfaceC18631q0
    public boolean hasNext() {
        return this.f94476f < this.f94473c;
    }

    @Override // p631t2.InterfaceC18631q0
    public long next() {
        C18598a.m90018g(hasNext());
        int i10 = this.f94476f;
        this.f94476f = i10 + 1;
        return m90187c(i10);
    }

    public C18622m(long j10, float f10) {
        this(0L, j10, f10);
    }
}
