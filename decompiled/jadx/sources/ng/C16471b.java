package ng;

import p416jg.C14892o;

/* JADX INFO: renamed from: ng.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C16471b {
    /* JADX INFO: renamed from: a */
    public static char m82769a(long j10) {
        char c10 = (char) j10;
        C14892o.m77289g(((long) c10) == j10, "Out of range: %s", j10);
        return c10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m82770b(char[] cArr, char c10) {
        for (char c11 : cArr) {
            if (c11 == c10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static char m82771c(byte b10, byte b11) {
        return (char) ((b10 << 8) | (b11 & 255));
    }
}
