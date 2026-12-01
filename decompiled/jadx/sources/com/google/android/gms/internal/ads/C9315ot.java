package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.DisplayMetrics;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ot */
/* JADX INFO: loaded from: classes4.dex */
public final class C9315ot {

    /* JADX INFO: renamed from: a */
    public static final char[] f54043a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: a */
    public static String m53995a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            char[] cArr2 = f54043a;
            int i11 = i10 + i10;
            cArr[i11] = cArr2[(b10 & 255) >>> 4];
            cArr[i11 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m53996b(String str) {
        int length = str.length();
        if ((length & 1) != 0) {
            C16412h0.m82600a("String must be of even-length");
            return null;
        }
        byte[] bArr = new byte[length >> 1];
        for (int i10 = 0; i10 < length; i10 += 2) {
            bArr[i10 / 2] = (byte) ((Character.digit(str.charAt(i10), 16) << 4) + Character.digit(str.charAt(i10 + 1), 16));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m53997c(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m53998d() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m53999e(DisplayMetrics displayMetrics) {
        return (displayMetrics == null || displayMetrics.density == LlmConfig.TEMPERATURE_MIN) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public static long m54000f(double d10, int i10, DisplayMetrics displayMetrics) {
        return Math.round(d10 / ((double) displayMetrics.density));
    }
}
