package ng;

import p416jg.C14892o;

/* JADX INFO: renamed from: ng.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C16478i {
    /* JADX INFO: renamed from: a */
    public static byte m82803a(long j10) {
        C14892o.m77289g((j10 >> 8) == 0, "out of range: %s", j10);
        return (byte) j10;
    }

    /* JADX INFO: renamed from: b */
    public static int m82804b(byte b10) {
        return b10 & 255;
    }
}
