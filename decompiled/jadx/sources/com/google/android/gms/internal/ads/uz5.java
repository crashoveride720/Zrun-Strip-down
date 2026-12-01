package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class uz5 implements hy5 {

    /* JADX INFO: renamed from: a */
    public final tw4 f58254a;

    /* JADX INFO: renamed from: b */
    public final cz5 f58255b;

    /* JADX INFO: renamed from: c */
    public int f58256c;

    /* JADX INFO: renamed from: d */
    public final C9100j1 f58257d;

    public uz5(tw4 tw4Var, final InterfaceC8995g6 interfaceC8995g6) {
        cz5 cz5Var = new cz5() { // from class: com.google.android.gms.internal.ads.tz5
            @Override // com.google.android.gms.internal.ads.cz5
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ dz5 mo47994a(oq5 oq5Var) {
                return new kx5(interfaceC8995g6);
            }
        };
        C9100j1 c9100j1 = new C9100j1(-1);
        this.f58254a = tw4Var;
        this.f58255b = cz5Var;
        this.f58257d = c9100j1;
        this.f58256c = 1048576;
    }

    /* JADX INFO: renamed from: a */
    public final uz5 m56810a(int i10) {
        this.f58256c = i10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final vz5 m56811b(C9332p9 c9332p9) {
        c9332p9.f54286b.getClass();
        return new vz5(c9332p9, this.f58254a, this.f58255b, iv5.f50103a, this.f58257d, this.f58256c, true, 0, null, null, null);
    }
}
