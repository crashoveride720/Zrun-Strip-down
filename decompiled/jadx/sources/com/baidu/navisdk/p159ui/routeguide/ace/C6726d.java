package com.baidu.navisdk.p159ui.routeguide.ace;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ace.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C6726d {

    /* JADX INFO: renamed from: a */
    private boolean f31807a;

    /* JADX INFO: renamed from: b */
    private boolean f31808b;

    /* JADX INFO: renamed from: c */
    private boolean f31809c;

    public /* synthetic */ C6726d(boolean z10, boolean z11, boolean z12, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33837a() {
        return this.f31809c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m33839b() {
        return this.f31807a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33841c() {
        return this.f31808b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6726d)) {
            return false;
        }
        C6726d c6726d = (C6726d) obj;
        return this.f31807a == c6726d.f31807a && this.f31808b == c6726d.f31808b && this.f31809c == c6726d.f31809c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        boolean z10 = this.f31807a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        boolean z11 = this.f31808b;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (i10 + r11) * 31;
        boolean z12 = this.f31809c;
        return i11 + (z12 ? 1 : z12);
    }

    public String toString() {
        return "RGACEStatusModel(isInArea=" + this.f31807a + ", isInGreen=" + this.f31808b + ", isHideView=" + this.f31809c + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m33836a(boolean z10) {
        this.f31809c = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m33838b(boolean z10) {
        this.f31807a = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m33840c(boolean z10) {
        this.f31808b = z10;
    }

    public C6726d(boolean z10, boolean z11, boolean z12) {
        this.f31807a = z10;
        this.f31808b = z11;
        this.f31809c = z12;
    }

    public C6726d() {
        this(false, false, false, 7, null);
    }
}
