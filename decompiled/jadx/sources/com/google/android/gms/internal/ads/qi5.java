package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public class qi5 {

    /* JADX INFO: renamed from: a */
    public int f55012a;

    /* JADX INFO: renamed from: a */
    public void mo54705a() {
        this.f55012a = 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m54706b() {
        return m54713i(4);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m54707c() {
        return m54713i(1);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m54708d() {
        return m54713i(536870912);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m54709e() {
        return m54713i(268435456);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m54710f() {
        return m54713i(67108864);
    }

    /* JADX INFO: renamed from: g */
    public final void m54711g(int i10) {
        this.f55012a = i10;
    }

    /* JADX INFO: renamed from: h */
    public final void m54712h(int i10) {
        this.f55012a = i10 | this.f55012a;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m54713i(int i10) {
        return (this.f55012a & i10) == i10;
    }
}
