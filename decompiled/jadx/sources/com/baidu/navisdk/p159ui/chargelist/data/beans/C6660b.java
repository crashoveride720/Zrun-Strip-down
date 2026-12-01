package com.baidu.navisdk.p159ui.chargelist.data.beans;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.data.beans.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C6660b {

    /* JADX INFO: renamed from: a */
    private final String f31488a;

    /* JADX INFO: renamed from: b */
    private final int f31489b;

    /* JADX INFO: renamed from: c */
    private boolean f31490c;

    /* JADX INFO: renamed from: a */
    public final String m33547a() {
        return this.f31488a;
    }

    /* JADX INFO: renamed from: b */
    public final int m33549b() {
        return this.f31489b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33550c() {
        return this.f31490c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6660b)) {
            return false;
        }
        C6660b c6660b = (C6660b) obj;
        return C15526s.m79938b(this.f31488a, c6660b.f31488a) && this.f31489b == c6660b.f31489b && this.f31490c == c6660b.f31490c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.f31488a.hashCode() * 31) + Integer.hashCode(this.f31489b)) * 31;
        boolean z10 = this.f31490c;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "ElectricityData(electricityName=" + this.f31488a + ", electricityType=" + this.f31489b + ", isCheck=" + this.f31490c + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m33548a(boolean z10) {
        this.f31490c = z10;
    }
}
