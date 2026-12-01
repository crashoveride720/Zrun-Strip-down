package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cy */
/* JADX INFO: loaded from: classes3.dex */
public final class C8427cy<B> {

    /* JADX INFO: renamed from: a */
    public final int f41082a;

    /* JADX INFO: renamed from: b */
    public final B f41083b;

    public C8427cy(int i10, B b10) {
        this.f41082a = i10;
        this.f41083b = b10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8427cy)) {
            return false;
        }
        C8427cy c8427cy = (C8427cy) obj;
        return this.f41082a == c8427cy.f41082a && C15526s.m79938b(this.f41083b, c8427cy.f41083b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f41082a) * 31;
        B b10 = this.f41083b;
        return iHashCode + (b10 != null ? b10.hashCode() : 0);
    }

    public String toString() {
        return "IntObjectPair(first=" + this.f41082a + ", second=" + this.f41083b + ")";
    }
}
