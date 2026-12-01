package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
public final class xb5 extends zb5 {
    public xb5(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zb5
    /* JADX INFO: renamed from: a */
    public final boolean mo57795a(Object obj, long j10) {
        return ac5.f42693f ? ac5.m46184p(obj, j10) : ac5.m46185q(obj, j10);
    }

    @Override // com.google.android.gms.internal.ads.zb5
    /* JADX INFO: renamed from: b */
    public final void mo57796b(Object obj, long j10, boolean z10) {
        if (ac5.f42693f) {
            ac5.m46186r(obj, j10, z10);
        } else {
            ac5.m46187s(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zb5
    /* JADX INFO: renamed from: c */
    public final float mo57797c(Object obj, long j10) {
        return Float.intBitsToFloat(this.f60980a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.ads.zb5
    /* JADX INFO: renamed from: d */
    public final void mo57798d(Object obj, long j10, float f10) {
        this.f60980a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.ads.zb5
    /* JADX INFO: renamed from: e */
    public final double mo57799e(Object obj, long j10) {
        return Double.longBitsToDouble(this.f60980a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.ads.zb5
    /* JADX INFO: renamed from: f */
    public final void mo57800f(Object obj, long j10, double d10) {
        this.f60980a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }
}
