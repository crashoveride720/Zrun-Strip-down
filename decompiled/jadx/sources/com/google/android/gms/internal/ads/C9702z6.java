package com.google.android.gms.internal.ads;

import com.p259uc.crashsdk.export.LogType;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.z6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9702z6 {

    /* JADX INFO: renamed from: a */
    public static final String[] f60821a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b */
    public static final int[] f60822b = {44100, 48000, LogType.UNEXP_KNOWN_REASON};

    /* JADX INFO: renamed from: c */
    public static final int[] f60823c = {LogType.UNEXP_KNOWN_REASON, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    public static final int[] f60824d = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e */
    public static final int[] f60825e = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f */
    public static final int[] f60826f = {LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g */
    public static final int[] f60827g = {8000, 16000, 24000, LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: a */
    public static int m58529a(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!m58540l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = i13 - 1;
        int i17 = f60822b[i14];
        if (i11 == 2) {
            i17 /= 2;
        } else if (i11 == 0) {
            i17 /= 4;
        }
        int i18 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f60823c[i16] : f60824d[i16]) * 12) / i17) + i18) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f60825e[i16] : f60826f[i16];
        } else {
            i15 = f60827g[i16];
        }
        if (i11 == 3) {
            return ((i15 * 144) / i17) + i18;
        }
        return (((i12 == 1 ? 72 : 144) * i15) / i17) + i18;
    }

    /* JADX INFO: renamed from: b */
    public static int m58530b(int i10) {
        int i11;
        int i12;
        if (!m58540l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = i10 >>> 12;
        int i14 = (i10 >>> 10) & 3;
        int i15 = i13 & 15;
        if (i15 == 0 || i15 == 15 || i14 == 3) {
            return -1;
        }
        return m58541m(i11, i12);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m58540l(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    /* JADX INFO: renamed from: m */
    public static int m58541m(int i10, int i11) {
        if (i11 != 1) {
            return i11 != 2 ? 384 : 1152;
        }
        return i10 == 3 ? 1152 : 576;
    }
}
