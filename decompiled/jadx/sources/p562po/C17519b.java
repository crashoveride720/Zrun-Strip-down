package p562po;

import p490n6.C16412h0;

/* JADX INFO: renamed from: po.b */
/* JADX INFO: loaded from: classes5.dex */
public class C17519b extends C17518a {
    /* JADX INFO: renamed from: a */
    public static int m85530a(double d10) {
        if (Double.isNaN(d10)) {
            C16412h0.m82600a("Cannot round NaN value.");
            return 0;
        }
        if (d10 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d10 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d10);
    }

    /* JADX INFO: renamed from: b */
    public static int m85531b(float f10) {
        if (!Float.isNaN(f10)) {
            return Math.round(f10);
        }
        C16412h0.m82600a("Cannot round NaN value.");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static long m85532c(double d10) {
        if (!Double.isNaN(d10)) {
            return Math.round(d10);
        }
        C16412h0.m82600a("Cannot round NaN value.");
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public static long m85533d(float f10) {
        return m85532c(f10);
    }
}
