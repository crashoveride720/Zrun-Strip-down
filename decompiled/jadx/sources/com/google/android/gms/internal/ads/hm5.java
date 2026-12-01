package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class hm5 {

    /* JADX INFO: renamed from: a */
    public final long f49353a;

    /* JADX INFO: renamed from: b */
    public final float f49354b;

    /* JADX INFO: renamed from: c */
    public final long f49355c;

    public /* synthetic */ hm5(gm5 gm5Var, byte[] bArr) {
        this.f49353a = gm5Var.m49792e();
        this.f49354b = gm5Var.m49793f();
        this.f49355c = gm5Var.m49794g();
    }

    /* JADX INFO: renamed from: a */
    public final gm5 m50395a() {
        return new gm5(this, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm5)) {
            return false;
        }
        hm5 hm5Var = (hm5) obj;
        return this.f49353a == hm5Var.f49353a && this.f49354b == hm5Var.f49354b && this.f49355c == hm5Var.f49355c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f49353a), Float.valueOf(this.f49354b), Long.valueOf(this.f49355c));
    }
}
