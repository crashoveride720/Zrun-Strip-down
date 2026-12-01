package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ve */
/* JADX INFO: loaded from: classes4.dex */
public final class C9561ve {

    /* JADX INFO: renamed from: a */
    public final String f58425a;

    /* JADX INFO: renamed from: b */
    public final int f58426b;

    /* JADX INFO: renamed from: c */
    public final Integer f58427c;

    /* JADX INFO: renamed from: d */
    public final Integer f58428d;

    /* JADX INFO: renamed from: e */
    public final float f58429e;

    /* JADX INFO: renamed from: f */
    public final boolean f58430f;

    /* JADX INFO: renamed from: g */
    public final boolean f58431g;

    /* JADX INFO: renamed from: h */
    public final boolean f58432h;

    /* JADX INFO: renamed from: i */
    public final boolean f58433i;

    /* JADX INFO: renamed from: j */
    public final int f58434j;

    public C9561ve(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f58425a = str;
        this.f58426b = i10;
        this.f58427c = num;
        this.f58428d = num2;
        this.f58429e = f10;
        this.f58430f = z10;
        this.f58431g = z11;
        this.f58432h = z12;
        this.f58433i = z13;
        this.f58434j = i11;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0115 A[Catch: RuntimeException -> 0x00b8, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x00b8, blocks: (B:33:0x00be, B:35:0x00c4, B:39:0x00d4, B:41:0x00d8, B:45:0x00e7, B:47:0x00eb, B:51:0x00fc, B:53:0x0100, B:57:0x0111, B:59:0x0115, B:60:0x011d, B:68:0x013b, B:66:0x012e, B:28:0x009f, B:23:0x008b), top: B:73:0x0081, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0139  */
    /* JADX INFO: renamed from: a */
    public static C9561ve m56946a(String str, C9449se c9449se) {
        float f10;
        int i10;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        int i15;
        String strTrim;
        int i16;
        g64.m49630a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), SystemInfoUtil.COMMA);
        int length = strArrSplit.length;
        int i17 = c9449se.f56402k;
        C9561ve c9561ve = null;
        if (length != i17) {
            Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(length), str};
            String str2 = m93.f52494a;
            t82.m56035c("SsaStyle", String.format(Locale.US, "Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", objArr));
            return null;
        }
        try {
            String strTrim2 = strArrSplit[c9449se.f56392a].trim();
            int i18 = c9449se.f56393b;
            int iM56949d = i18 != -1 ? m56949d(strArrSplit[i18].trim()) : -1;
            int i19 = c9449se.f56394c;
            Integer numM56947b = i19 != -1 ? m56947b(strArrSplit[i19].trim()) : null;
            int i20 = c9449se.f56395d;
            Integer numM56947b2 = i20 != -1 ? m56947b(strArrSplit[i20].trim()) : null;
            int i21 = c9449se.f56396e;
            try {
                if (i21 != -1) {
                    String strTrim3 = strArrSplit[i21].trim();
                    try {
                        f10 = Float.parseFloat(strTrim3);
                        c9561ve = null;
                    } catch (NumberFormatException e10) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strTrim3).length() + 29);
                        sb2.append("Failed to parse font size: '");
                        sb2.append(strTrim3);
                        sb2.append("'");
                        t82.m56036d("SsaStyle", sb2.toString(), e10);
                        f10 = -3.4028235E38f;
                    }
                    i10 = c9449se.f56397f;
                    boolean z13 = false;
                    if (i10 == -1 && m56950e(strArrSplit[i10].trim())) {
                        z13 = true;
                    }
                    i11 = c9449se.f56398g;
                    if (i11 == -1 && m56950e(strArrSplit[i11].trim())) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i12 = c9449se.f56399h;
                    if (i12 == -1 && m56950e(strArrSplit[i12].trim())) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    i13 = c9449se.f56400i;
                    if (i13 == -1 && m56950e(strArrSplit[i13].trim())) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    i14 = c9449se.f56401j;
                    if (i14 != -1) {
                        strTrim = strArrSplit[i14].trim();
                        try {
                            i16 = Integer.parseInt(strTrim.trim());
                            if (i16 != 1 || i16 == 3) {
                                i15 = i16;
                            } else {
                                t82.m56035c("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(strTrim)));
                                i15 = -1;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        i15 = -1;
                    }
                    return new C9561ve(strTrim2, iM56949d, numM56947b, numM56947b2, f10, z13, z10, z11, z12, i15);
                }
                f10 = -3.4028235E38f;
                i10 = c9449se.f56397f;
                boolean z14 = false;
                if (i10 == -1) {
                }
                i11 = c9449se.f56398g;
                if (i11 == -1) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                i12 = c9449se.f56399h;
                if (i12 == -1) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                i13 = c9449se.f56400i;
                if (i13 == -1) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                i14 = c9449se.f56401j;
                if (i14 != -1) {
                    strTrim = strArrSplit[i14].trim();
                    i16 = Integer.parseInt(strTrim.trim());
                    if (i16 != 1) {
                    }
                    i15 = i16;
                } else {
                    i15 = -1;
                }
                return new C9561ve(strTrim2, iM56949d, numM56947b, numM56947b2, f10, z14, z10, z11, z12, i15);
            } catch (RuntimeException e11) {
                e = e11;
                StringBuilder sb3 = new StringBuilder(str.length() + 36);
                sb3.append("Skipping malformed 'Style:' line: '");
                sb3.append(str);
                sb3.append("'");
                t82.m56036d("SsaStyle", sb3.toString(), e);
                return c9561ve;
            }
        } catch (RuntimeException e12) {
            e = e12;
            c9561ve = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Integer m56947b(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            g64.m49630a(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(fd4.m49195a(((j10 >> 24) & 255) ^ 255), fd4.m49195a(j10 & 255), fd4.m49195a((j10 >> 8) & 255), fd4.m49195a((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
            sb2.append("Failed to parse color expression: '");
            sb2.append(str);
            sb2.append("'");
            t82.m56036d("SsaStyle", sb2.toString(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m56949d(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return i10;
                default:
                    t82.m56035c("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(str)));
                    return -1;
            }
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m56950e(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 33);
            sb2.append("Failed to parse boolean value: '");
            sb2.append(str);
            sb2.append("'");
            t82.m56036d("SsaStyle", sb2.toString(), e10);
            return false;
        }
    }
}
