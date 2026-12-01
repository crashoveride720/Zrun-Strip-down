package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class jp4 {

    /* JADX INFO: renamed from: a */
    public final ip4 f50933a;

    /* JADX INFO: renamed from: b */
    public final long[] f50934b;

    public jp4() {
        this(new ip4(), new long[10]);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ jp4 m51450a(jp4 jp4Var, hp4 hp4Var) {
        m51451b(jp4Var, hp4Var);
        return jp4Var;
    }

    /* JADX INFO: renamed from: b */
    public static jp4 m51451b(jp4 jp4Var, hp4 hp4Var) {
        ip4 ip4Var = hp4Var.f49390a;
        ip4 ip4Var2 = jp4Var.f50933a;
        long[] jArr = ip4Var2.f50025a;
        long[] jArr2 = ip4Var.f50025a;
        long[] jArr3 = hp4Var.f49391b;
        sp4.m55794e(jArr, jArr2, jArr3);
        long[] jArr4 = ip4Var2.f50026b;
        long[] jArr5 = ip4Var.f50026b;
        long[] jArr6 = ip4Var.f50027c;
        sp4.m55794e(jArr4, jArr5, jArr6);
        sp4.m55794e(ip4Var2.f50027c, jArr6, jArr3);
        sp4.m55794e(jp4Var.f50934b, jArr2, jArr5);
        return jp4Var;
    }

    public jp4(ip4 ip4Var, long[] jArr) {
        this.f50933a = ip4Var;
        this.f50934b = jArr;
    }

    public jp4(hp4 hp4Var) {
        this();
        m51451b(this, hp4Var);
    }
}
