package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.g5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8994g5 implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9104j5 f48134a;

    /* JADX INFO: renamed from: b */
    public final long f48135b;

    /* JADX INFO: renamed from: c */
    public final long f48136c;

    /* JADX INFO: renamed from: d */
    public final long f48137d;

    /* JADX INFO: renamed from: e */
    public final long f48138e;

    /* JADX INFO: renamed from: f */
    public final long f48139f;

    public C8994g5(InterfaceC9104j5 interfaceC9104j5, long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f48134a = interfaceC9104j5;
        this.f48135b = j10;
        this.f48136c = j12;
        this.f48137d = j13;
        this.f48138e = j14;
        this.f48139f = j15;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        C8958f7 c8958f7 = new C8958f7(j10, C9069i5.m50598a(this.f48134a.mo49653a(j10), 0L, this.f48136c, this.f48137d, this.f48138e, this.f48139f));
        return new C8846c7(c8958f7, c8958f7);
    }

    /* JADX INFO: renamed from: c */
    public final long m49596c(long j10) {
        return this.f48134a.mo49653a(j10);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long m49597d() {
        return this.f48136c;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long m49598e() {
        return this.f48137d;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m49599f() {
        return this.f48138e;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long m49600g() {
        return this.f48139f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f48135b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
