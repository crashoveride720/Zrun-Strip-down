package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.gi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9877gi extends AbstractC9916ii {
    public C9877gi(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: a */
    public final double mo59100a(Object obj, long j10) {
        return Double.longBitsToDouble(this.f61853a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: b */
    public final float mo59101b(Object obj, long j10) {
        return Float.intBitsToFloat(this.f61853a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: c */
    public final void mo59102c(Object obj, long j10, boolean z10) {
        if (C9936ji.f61883h) {
            C9936ji.m59144d(obj, j10, r5 ? (byte) 1 : (byte) 0);
        } else {
            C9936ji.m59145e(obj, j10, z10 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: d */
    public final void mo59103d(Object obj, long j10, byte b10) {
        if (C9936ji.f61883h) {
            C9936ji.m59144d(obj, j10, b10);
        } else {
            C9936ji.m59145e(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: e */
    public final void mo59104e(Object obj, long j10, double d10) {
        this.f61853a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: f */
    public final void mo59105f(Object obj, long j10, float f10) {
        this.f61853a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: g */
    public final boolean mo59106g(Object obj, long j10) {
        return C9936ji.f61883h ? C9936ji.m59165y(obj, j10) : C9936ji.m59166z(obj, j10);
    }
}
