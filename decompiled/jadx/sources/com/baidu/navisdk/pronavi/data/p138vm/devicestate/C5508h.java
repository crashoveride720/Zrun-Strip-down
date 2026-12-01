package com.baidu.navisdk.pronavi.data.p138vm.devicestate;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5508h {

    /* JADX INFO: renamed from: a */
    private boolean f26913a;

    /* JADX INFO: renamed from: b */
    private int f26914b;

    public C5508h(boolean z10, int i10) {
        this.f26913a = z10;
        this.f26914b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m26864a() {
        return this.f26914b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26867b() {
        return this.f26913a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5508h)) {
            return false;
        }
        C5508h c5508h = (C5508h) obj;
        return this.f26913a == c5508h.f26913a && this.f26914b == c5508h.f26914b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.f26913a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return (r10 * 31) + Integer.hashCode(this.f26914b);
    }

    public String toString() {
        return "RGVolumeIconData(isShow=" + this.f26913a + ", volumeIconId=" + this.f26914b + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m26866a(boolean z10) {
        this.f26913a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m26865a(int i10) {
        this.f26914b = i10;
    }
}
