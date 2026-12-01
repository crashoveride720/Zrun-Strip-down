package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.se */
/* JADX INFO: loaded from: classes4.dex */
public final class C9449se {

    /* JADX INFO: renamed from: a */
    public final int f56392a;

    /* JADX INFO: renamed from: b */
    public final int f56393b;

    /* JADX INFO: renamed from: c */
    public final int f56394c;

    /* JADX INFO: renamed from: d */
    public final int f56395d;

    /* JADX INFO: renamed from: e */
    public final int f56396e;

    /* JADX INFO: renamed from: f */
    public final int f56397f;

    /* JADX INFO: renamed from: g */
    public final int f56398g;

    /* JADX INFO: renamed from: h */
    public final int f56399h;

    /* JADX INFO: renamed from: i */
    public final int f56400i;

    /* JADX INFO: renamed from: j */
    public final int f56401j;

    /* JADX INFO: renamed from: k */
    public final int f56402k;

    public C9449se(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        this.f56392a = i10;
        this.f56393b = i11;
        this.f56394c = i12;
        this.f56395d = i13;
        this.f56396e = i14;
        this.f56397f = i15;
        this.f56398g = i16;
        this.f56399h = i17;
        this.f56400i = i18;
        this.f56401j = i19;
        this.f56402k = i20;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static C9449se m55621a(String str) {
        String[] strArrSplit = TextUtils.split(str.substring(7), SystemInfoUtil.COMMA);
        int i10 = 0;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i10 >= length) {
                if (i11 != -1) {
                    return new C9449se(i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, length);
                }
                return null;
            }
            String strM53735a = o54.m53735a(strArrSplit[i10].trim());
            switch (strM53735a.hashCode()) {
                case -1178781136:
                    if (strM53735a.equals("italic")) {
                        i17 = i10;
                    }
                    break;
                case -1026963764:
                    if (strM53735a.equals("underline")) {
                        i18 = i10;
                    }
                    break;
                case -192095652:
                    if (strM53735a.equals("strikeout")) {
                        i19 = i10;
                    }
                    break;
                case -70925746:
                    if (strM53735a.equals("primarycolour")) {
                        i13 = i10;
                    }
                    break;
                case 3029637:
                    if (strM53735a.equals("bold")) {
                        i16 = i10;
                    }
                    break;
                case 3373707:
                    if (strM53735a.equals("name")) {
                        i11 = i10;
                    }
                    break;
                case 366554320:
                    if (strM53735a.equals("fontsize")) {
                        i15 = i10;
                    }
                    break;
                case 767321349:
                    if (strM53735a.equals("borderstyle")) {
                        i20 = i10;
                    }
                    break;
                case 1767875043:
                    if (strM53735a.equals("alignment")) {
                        i12 = i10;
                    }
                    break;
                case 1988365454:
                    if (strM53735a.equals("outlinecolour")) {
                        i14 = i10;
                    }
                    break;
            }
            i10++;
        }
    }
}
