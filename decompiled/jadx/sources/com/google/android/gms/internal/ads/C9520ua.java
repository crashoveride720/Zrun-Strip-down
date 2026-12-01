package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ua */
/* JADX INFO: loaded from: classes4.dex */
public final class C9520ua extends C9403r5 implements InterfaceC8924eb {

    /* JADX INFO: renamed from: h */
    public final long f57840h;

    /* JADX INFO: renamed from: i */
    public final long f57841i;

    public C9520ua(long j10, long j11, int i10, int i11, boolean z10, boolean z11, long j12) {
        super(j10, j11, i10, i11, false, z11);
        this.f57840h = j12;
        this.f57841i = j10 == -1 ? -1L : j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: I0 */
    public final long mo48141I0() {
        return this.f57841i;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: J0 */
    public final int mo48142J0() {
        return m54967f();
    }

    @Override // com.google.android.gms.internal.ads.C9403r5, com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        long j11 = this.f57840h;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            long j12 = this.f57841i;
            if (j12 != -1) {
                C8958f7 c8958f7 = new C8958f7(Math.max(0L, j11 - m54964c(m54965d() + ((long) m54966e()))), Math.max(m54965d(), j12 - ((long) m54966e())));
                return new C8846c7(c8958f7, c8958f7);
            }
        }
        return super.mo46908a(j10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: b */
    public final long mo48143b(long j10) {
        return m54964c(j10);
    }

    /* JADX INFO: renamed from: h */
    public final C9520ua m56443h(long j10) {
        return new C9520ua(j10, m54965d(), m54967f(), m54966e(), false, false, this.f57840h);
    }

    @Override // com.google.android.gms.internal.ads.C9403r5, com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        long j10 = this.f57840h;
        return j10 != -9223372036854775807L ? j10 : super.mo46909k();
    }

    public C9520ua(long j10, long j11, int i10, int i11, boolean z10, long j12) {
        this(j10, j11, i10, i11, false, true, j12);
    }

    public C9520ua(long j10, long j11, C9665y6 c9665y6, boolean z10) {
        this(j10, j11, c9665y6.f60110f, c9665y6.f60107c, false, true, -9223372036854775807L);
    }
}
