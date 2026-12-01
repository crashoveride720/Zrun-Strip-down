package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ed */
/* JADX INFO: loaded from: classes4.dex */
public final class C8926ed implements InterfaceC9149kd {

    /* JADX INFO: renamed from: a */
    public final C9292o6 f46881a;

    /* JADX INFO: renamed from: b */
    public final C9255n6 f46882b;

    /* JADX INFO: renamed from: c */
    public long f46883c = -1;

    /* JADX INFO: renamed from: d */
    public long f46884d = -1;

    public C8926ed(C9292o6 c9292o6, C9255n6 c9255n6) {
        this.f46881a = c9292o6;
        this.f46882b = c9255n6;
    }

    /* JADX INFO: renamed from: a */
    public final void m48662a(long j10) {
        this.f46883c = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9149kd
    /* JADX INFO: renamed from: b */
    public final void mo48178b(long j10) {
        long[] jArr = this.f46882b.f53139a;
        this.f46884d = jArr[m93.m52694O(jArr, j10, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9149kd
    /* JADX INFO: renamed from: c */
    public final long mo48179c(InterfaceC8845c6 interfaceC8845c6) {
        long j10 = this.f46884d;
        if (j10 < 0) {
            return -1L;
        }
        this.f46884d = -1L;
        return -(j10 + 2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9149kd
    public final InterfaceC8920e7 zzc() {
        g64.m49637h(this.f46883c != -1);
        return new C9180l6(this.f46881a, this.f46883c);
    }
}
