package com.baidu.navisdk.p159ui.routeguide.ace;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ace.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C6728f {

    /* JADX INFO: renamed from: a */
    private final boolean f31811a;

    /* JADX INFO: renamed from: b */
    private final C6724b f31812b;

    public C6728f(boolean z10, C6724b c6724b) {
        c6724b.getClass();
        this.f31811a = z10;
        this.f31812b = c6724b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6728f)) {
            return false;
        }
        C6728f c6728f = (C6728f) obj;
        return this.f31811a == c6728f.f31811a && C15526s.m79938b(this.f31812b, c6728f.f31812b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.f31811a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return (r10 * 31) + this.f31812b.hashCode();
    }

    public String toString() {
        return "RGSmartTrafficModel(isInArea=" + this.f31811a + ", panelData=" + this.f31812b + ')';
    }
}
