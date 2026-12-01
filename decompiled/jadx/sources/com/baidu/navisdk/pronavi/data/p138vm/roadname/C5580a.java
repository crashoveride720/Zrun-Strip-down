package com.baidu.navisdk.pronavi.data.p138vm.roadname;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.roadname.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5580a {

    /* JADX INFO: renamed from: a */
    private boolean f27110a;

    /* JADX INFO: renamed from: b */
    private int f27111b;

    public C5580a(boolean z10, int i10) {
        this.f27110a = z10;
        this.f27111b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m27167a() {
        return this.f27111b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27168b() {
        return this.f27110a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5580a)) {
            return false;
        }
        C5580a c5580a = (C5580a) obj;
        return this.f27110a == c5580a.f27110a && this.f27111b == c5580a.f27111b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.f27110a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return (r10 * 31) + Integer.hashCode(this.f27111b);
    }

    public String toString() {
        return "RGRoadNameTunnelData(open=" + this.f27110a + ", distance=" + this.f27111b + ')';
    }
}
