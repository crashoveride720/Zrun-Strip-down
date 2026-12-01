package com.umeng.commonsdk.config;

/* JADX INFO: renamed from: com.umeng.commonsdk.config.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11919a {
    /* JADX INFO: renamed from: a */
    public static boolean m65359a(long j10, int i10) {
        return i10 >= 0 && i10 <= 63 && (j10 & (1 << i10)) != 0;
    }

    /* JADX INFO: renamed from: b */
    public static long m65361b(long j10, int i10) {
        return (i10 < 0 || i10 > 63) ? j10 : j10 | (1 << i10);
    }

    /* JADX INFO: renamed from: c */
    public static long m65363c(long j10, int i10) {
        return (i10 < 0 || i10 > 63) ? j10 : j10 & (~(1 << i10));
    }

    /* JADX INFO: renamed from: b */
    public static int m65360b(int i10, int i11) {
        return i10 | (1 << i11);
    }

    /* JADX INFO: renamed from: c */
    public static int m65362c(int i10, int i11) {
        return i10 & (~(1 << i11));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65358a(int i10, int i11) {
        return i11 >= 0 && i11 <= 31 && (i10 & (1 << i11)) != 0;
    }
}
