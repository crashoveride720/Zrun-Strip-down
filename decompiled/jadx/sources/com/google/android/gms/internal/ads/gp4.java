package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class gp4 extends fp4 {

    /* JADX INFO: renamed from: d */
    public final long[] f48458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp4(jp4 jp4Var) {
        super(new long[10], new long[10], new long[10]);
        long[] jArr = new long[10];
        this.f48458d = jArr;
        long[] jArr2 = this.f47679a;
        ip4 ip4Var = jp4Var.f50933a;
        sp4.m55790a(jArr2, ip4Var.f50026b, ip4Var.f50025a);
        long[] jArr3 = this.f47680b;
        ip4 ip4Var2 = jp4Var.f50933a;
        sp4.m55791b(jArr3, ip4Var2.f50026b, ip4Var2.f50025a);
        System.arraycopy(jp4Var.f50933a.f50027c, 0, jArr, 0, 10);
        sp4.m55794e(this.f47681c, jp4Var.f50934b, np4.f53459b);
    }

    @Override // com.google.android.gms.internal.ads.fp4
    /* JADX INFO: renamed from: a */
    public final void mo49412a(long[] jArr, long[] jArr2) {
        sp4.m55794e(jArr, jArr2, this.f48458d);
    }
}
