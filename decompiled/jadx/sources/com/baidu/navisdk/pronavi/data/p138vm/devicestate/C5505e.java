package com.baidu.navisdk.pronavi.data.p138vm.devicestate;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5505e {

    /* JADX INFO: renamed from: a */
    private boolean f26906a;

    /* JADX INFO: renamed from: b */
    private int f26907b;

    /* JADX INFO: renamed from: a */
    public final int m26851a() {
        return this.f26907b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26853b() {
        return this.f26906a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5505e)) {
            return false;
        }
        C5505e c5505e = (C5505e) obj;
        return this.f26906a == c5505e.f26906a && this.f26907b == c5505e.f26907b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.f26906a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return (r10 * 31) + Integer.hashCode(this.f26907b);
    }

    public String toString() {
        return "RGServiceSubscribeData(isShow=" + this.f26906a + ", subscribeNum=" + this.f26907b + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m26852a(boolean z10) {
        this.f26906a = z10;
    }
}
