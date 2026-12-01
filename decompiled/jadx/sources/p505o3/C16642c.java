package p505o3;

import p631t2.C18615i0;

/* JADX INFO: renamed from: o3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C16642c implements InterfaceC16640a {

    /* JADX INFO: renamed from: a */
    public final int f86510a;

    /* JADX INFO: renamed from: b */
    public final int f86511b;

    /* JADX INFO: renamed from: c */
    public final int f86512c;

    /* JADX INFO: renamed from: d */
    public final int f86513d;

    public C16642c(int i10, int i11, int i12, int i13) {
        this.f86510a = i10;
        this.f86511b = i11;
        this.f86512c = i12;
        this.f86513d = i13;
    }

    /* JADX INFO: renamed from: b */
    public static C16642c m83426b(C18615i0 c18615i0) {
        int iM90136y = c18615i0.m90136y();
        c18615i0.m90114b0(8);
        int iM90136y2 = c18615i0.m90136y();
        int iM90136y3 = c18615i0.m90136y();
        c18615i0.m90114b0(4);
        int iM90136y4 = c18615i0.m90136y();
        c18615i0.m90114b0(12);
        return new C16642c(iM90136y, iM90136y2, iM90136y3, iM90136y4);
    }

    /* JADX INFO: renamed from: a */
    public boolean m83427a() {
        return (this.f86511b & 16) == 16;
    }

    @Override // p505o3.InterfaceC16640a
    public int getType() {
        return 1751742049;
    }
}
