package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.te */
/* JADX INFO: loaded from: classes4.dex */
public final class C9487te {

    /* JADX INFO: renamed from: c */
    public static final Pattern f56960c = Pattern.compile("\\{([^}]*)\\}");

    /* JADX INFO: renamed from: d */
    public static final Pattern f56961d;

    /* JADX INFO: renamed from: e */
    public static final Pattern f56962e;

    /* JADX INFO: renamed from: f */
    public static final Pattern f56963f;

    /* JADX INFO: renamed from: a */
    public final int f56964a;

    /* JADX INFO: renamed from: b */
    public final PointF f56965b;

    static {
        String str = m93.f52494a;
        Locale locale = Locale.US;
        f56961d = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f56962e = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f56963f = Pattern.compile("\\\\an(\\d+)");
    }

    public C9487te(int i10, PointF pointF) {
        this.f56964a = i10;
        this.f56965b = pointF;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091 A[Catch: RuntimeException -> 0x000a, TryCatch #1 {RuntimeException -> 0x000a, blocks: (B:23:0x0085, B:25:0x0091, B:27:0x0097, B:28:0x009c), top: B:37:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x000a A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static C9487te m56111a(String str) {
        Matcher matcher;
        int iM56949d;
        String strGroup;
        PointF pointF;
        String strGroup2;
        String strGroup3;
        Matcher matcher2 = f56960c.matcher(str);
        PointF pointF2 = null;
        int i10 = -1;
        while (matcher2.find()) {
            String strGroup4 = matcher2.group(1);
            strGroup4.getClass();
            try {
                Matcher matcher3 = f56961d.matcher(strGroup4);
                Matcher matcher4 = f56962e.matcher(strGroup4);
                boolean zFind = matcher3.find();
                boolean zFind2 = matcher4.find();
                if (zFind) {
                    if (zFind2) {
                        StringBuilder sb2 = new StringBuilder(strGroup4.length() + 82);
                        sb2.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                        sb2.append(strGroup4);
                        sb2.append("'");
                        t82.m56034b("SsaStyle.Overrides", sb2.toString());
                    }
                    strGroup2 = matcher3.group(1);
                    strGroup3 = matcher3.group(2);
                } else {
                    if (zFind2) {
                        strGroup2 = matcher4.group(1);
                        strGroup3 = matcher4.group(2);
                    } else {
                        pointF = null;
                    }
                    if (pointF != null) {
                        pointF2 = pointF;
                    }
                    try {
                        matcher = f56963f.matcher(strGroup4);
                        if (matcher.find()) {
                            strGroup = matcher.group(1);
                            if (strGroup != null) {
                                throw null;
                            }
                            iM56949d = C9561ve.m56949d(strGroup);
                        } else {
                            iM56949d = -1;
                        }
                        if (iM56949d != -1) {
                            i10 = iM56949d;
                        }
                    } catch (RuntimeException unused) {
                    }
                }
                if (strGroup2 == null) {
                    throw null;
                }
                float f10 = Float.parseFloat(strGroup2.trim());
                if (strGroup3 == null) {
                    throw null;
                }
                pointF = new PointF(f10, Float.parseFloat(strGroup3.trim()));
                if (pointF != null) {
                    pointF2 = pointF;
                }
                matcher = f56963f.matcher(strGroup4);
                if (matcher.find()) {
                    strGroup = matcher.group(1);
                    if (strGroup != null) {
                        throw null;
                    }
                    iM56949d = C9561ve.m56949d(strGroup);
                } else {
                    iM56949d = -1;
                }
                if (iM56949d != -1) {
                    i10 = iM56949d;
                }
            } catch (RuntimeException unused2) {
            }
        }
        return new C9487te(i10, pointF2);
    }

    /* JADX INFO: renamed from: b */
    public static String m56112b(String str) {
        return f56960c.matcher(str).replaceAll("");
    }
}
