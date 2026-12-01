package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9691yw {

    /* JADX INFO: renamed from: a */
    public final int f60523a;

    /* JADX INFO: renamed from: b */
    public final String f60524b;

    /* JADX INFO: renamed from: c */
    public final int f60525c;

    /* JADX INFO: renamed from: d */
    public final lv5[] f60526d;

    /* JADX INFO: renamed from: e */
    public int f60527e;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public C9691yw(String str, lv5... lv5VarArr) {
        int length = lv5VarArr.length;
        int i10 = 1;
        g64.m49630a(length > 0);
        this.f60524b = str;
        this.f60526d = lv5VarArr;
        this.f60523a = length;
        String str2 = lv5VarArr[0].f52281p;
        this.f60525c = TextUtils.isEmpty(str2) ? C9676yh.m58228f(lv5VarArr[0].f52280o) : C9676yh.m58228f(str2);
        lv5 lv5Var = lv5VarArr[0];
        String strM58389c = m58389c(lv5Var.f52269d);
        int i11 = lv5Var.f52271f | 16384;
        while (true) {
            lv5[] lv5VarArr2 = this.f60526d;
            if (i10 >= lv5VarArr2.length) {
                return;
            }
            lv5 lv5Var2 = lv5VarArr2[i10];
            String str3 = lv5Var2.f52269d;
            if (!strM58389c.equals(m58389c(str3))) {
                m58390d("languages", lv5VarArr2[0].f52269d, str3, i10);
                return;
            } else {
                if (i11 != (lv5Var2.f52271f | 16384)) {
                    m58390d("role flags", Integer.toBinaryString(lv5VarArr2[0].f52271f), Integer.toBinaryString(this.f60526d[i10].f52271f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m58389c(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* JADX INFO: renamed from: d */
    public static void m58390d(String str, String str2, String str3, int i10) {
        int length = String.valueOf(str2).length();
        int length2 = String.valueOf(str3).length();
        StringBuilder sb2 = new StringBuilder(str.length() + 40 + length + 17 + length2 + 9 + String.valueOf(i10).length() + 1);
        sb2.append("Different ");
        sb2.append(str);
        sb2.append(" combined in one TrackGroup: '");
        sb2.append(str2);
        sb2.append("' (track 0) and '");
        sb2.append(str3);
        sb2.append("' (track ");
        sb2.append(i10);
        sb2.append(")");
        t82.m56038f("TrackGroup", "", new IllegalStateException(sb2.toString()));
    }

    /* JADX INFO: renamed from: a */
    public final lv5 m58391a(int i10) {
        return this.f60526d[i10];
    }

    /* JADX INFO: renamed from: b */
    public final int m58392b(lv5 lv5Var) {
        int i10 = 0;
        while (true) {
            lv5[] lv5VarArr = this.f60526d;
            if (i10 >= lv5VarArr.length) {
                return -1;
            }
            if (lv5Var == lv5VarArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9691yw.class == obj.getClass()) {
            C9691yw c9691yw = (C9691yw) obj;
            if (this.f60524b.equals(c9691yw.f60524b) && Arrays.equals(this.f60526d, c9691yw.f60526d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f60527e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((this.f60524b.hashCode() + 527) * 31) + Arrays.hashCode(this.f60526d);
        this.f60527e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String string = Arrays.toString(this.f60526d);
        String str = this.f60524b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(string).length());
        sb2.append(str);
        sb2.append(": ");
        sb2.append(string);
        return sb2.toString();
    }
}
