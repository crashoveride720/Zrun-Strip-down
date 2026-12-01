package com.baidu.navisdk;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4820j {

    /* JADX INFO: renamed from: a */
    private static boolean f22758a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f22759b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f22760c = false;

    /* JADX INFO: renamed from: d */
    private static int f22761d = 2;

    /* JADX INFO: renamed from: a */
    public static int m21703a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 1;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            try {
                int i11 = Integer.parseInt(strArrSplit[i10]) - Integer.parseInt(strArrSplit2[i10]);
                if (i11 != 0) {
                    return i11;
                }
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
        if (strArrSplit.length < strArrSplit2.length) {
            return -1;
        }
        return strArrSplit.length > strArrSplit2.length ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m21707b() {
        return "7.1.2";
    }

    /* JADX INFO: renamed from: c */
    public static boolean m21708c() {
        return f22759b;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21709d() {
        return f22761d == 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21710e() {
        return f22758a;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21711f() {
        return f22761d == 1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m21712g() {
        return f22761d == 3;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21713h() {
        int i10 = f22761d;
        return i10 == 1 || i10 == 3;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m21714i() {
        return f22760c;
    }

    /* JADX INFO: renamed from: a */
    public static void m21705a(int i10) {
        f22758a = i10 == 2;
        f22761d = i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m21706a(boolean z10) {
        f22760c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static String m21704a() {
        return "19.2.0";
    }
}
