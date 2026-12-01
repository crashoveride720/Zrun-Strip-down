package com.baidu.p057b.p058a;

/* JADX INFO: renamed from: com.baidu.b.a.f */
/* JADX INFO: loaded from: classes.dex */
class C3524f {

    /* JADX INFO: renamed from: a */
    public static int f16271a = 5;

    /* JADX INFO: renamed from: b */
    public static int f16272b = 40;

    /* JADX INFO: renamed from: c */
    private C3520b f16273c;

    public C3524f() {
        C3520b c3520b = new C3520b(f16272b);
        this.f16273c = c3520b;
        c3520b.m15253a(0, f16272b, true);
    }

    /* JADX INFO: renamed from: a */
    public void m15280a(C3520b c3520b, int i10, int i11, int i12) {
        C3520b c3520bM15262c = this.f16273c.m15262c(i10, i10 + i11);
        if (i12 == 0) {
            c3520bM15262c.m15255a(c3520b);
        } else if (i12 == 2) {
            c3520bM15262c.m15266d(c3520b);
        } else if (i12 != 3) {
            c3520bM15262c.m15263c(c3520b);
        } else {
            c3520bM15262c.m15260b(c3520b);
        }
        for (int i13 = 0; i13 < i11; i13++) {
            this.f16273c.m15254a(i10 + i13, c3520bM15262c.m15264c(i13));
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15281a() {
        return this.f16273c.m15256a();
    }
}
