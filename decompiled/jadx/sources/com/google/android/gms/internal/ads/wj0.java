package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class wj0 {

    /* JADX INFO: renamed from: e */
    public static final wj0 f59116e = new wj0(null, new C8764a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: f */
    public static final C8764a f59117f = new C8764a(0).m45880b(0);

    /* JADX INFO: renamed from: d */
    public final C8764a[] f59121d;

    /* JADX INFO: renamed from: b */
    public final long f59119b = 0;

    /* JADX INFO: renamed from: a */
    public final int f59118a = 0;

    /* JADX INFO: renamed from: c */
    public final int f59120c = 0;

    static {
        String str = m93.f52494a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public wj0(Object obj, C8764a[] c8764aArr, long j10, long j11, int i10) {
        this.f59121d = c8764aArr;
    }

    /* JADX INFO: renamed from: a */
    public final C8764a m57438a(int i10) {
        return i10 < 0 ? f59117f : this.f59121d[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wj0.class == obj.getClass() && Arrays.equals(this.f59121d, ((wj0) obj).f59121d);
    }

    public final int hashCode() {
        return (((int) (-9223372036854775807L)) * 961) + Arrays.hashCode(this.f59121d);
    }

    public final String toString() {
        return "AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[])";
    }
}
