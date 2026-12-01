package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.d7 */
/* JADX INFO: loaded from: classes4.dex */
public class C8884d7 implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final long f45762a;

    /* JADX INFO: renamed from: b */
    public final C8846c7 f45763b;

    public C8884d7(long j10, long j11) {
        this.f45762a = j10;
        C8958f7 c8958f7 = j11 == 0 ? C8958f7.f47379c : new C8958f7(0L, j11);
        this.f45763b = new C8846c7(c8958f7, c8958f7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        return this.f45763b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f45762a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return false;
    }
}
