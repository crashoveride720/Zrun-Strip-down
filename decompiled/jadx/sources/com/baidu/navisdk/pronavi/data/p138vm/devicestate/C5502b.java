package com.baidu.navisdk.pronavi.data.p138vm.devicestate;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5502b {

    /* JADX INFO: renamed from: a */
    private boolean f26879a;

    /* JADX INFO: renamed from: b */
    private int f26880b;

    /* JADX INFO: renamed from: c */
    private int f26881c;

    /* JADX INFO: renamed from: d */
    private boolean f26882d;

    /* JADX INFO: renamed from: a */
    public final int m26792a() {
        return this.f26881c;
    }

    /* JADX INFO: renamed from: b */
    public final int m26793b() {
        return this.f26880b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26794c() {
        return this.f26879a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26795d() {
        return this.f26882d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5502b)) {
            return false;
        }
        C5502b c5502b = (C5502b) obj;
        return this.f26879a == c5502b.f26879a && this.f26880b == c5502b.f26880b && this.f26881c == c5502b.f26881c && this.f26882d == c5502b.f26882d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z10 = this.f26879a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iHashCode = ((((r10 * 31) + Integer.hashCode(this.f26880b)) * 31) + Integer.hashCode(this.f26881c)) * 31;
        boolean z11 = this.f26882d;
        return iHashCode + (z11 ? 1 : z11);
    }

    public String toString() {
        return "RGCurAreaStateData(isShow=" + this.f26879a + ", areaState=" + this.f26880b + ", areaIconId=" + this.f26881c + ", isShowForSimpleGuide=" + this.f26882d + ')';
    }
}
