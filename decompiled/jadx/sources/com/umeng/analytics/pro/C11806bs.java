package com.umeng.analytics.pro;

import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bs */
/* JADX INFO: loaded from: classes3.dex */
public class C11806bs {

    /* JADX INFO: renamed from: a */
    private static final String f66988a = "OpenId";

    /* JADX INFO: renamed from: b */
    private static boolean f66989b = false;

    /* JADX INFO: renamed from: a */
    public static void m64705a(boolean z10) {
        Log.d(f66988a, "setDebug:" + z10);
        f66989b = z10;
    }

    /* JADX INFO: renamed from: b */
    public static void m64706b(String str, Object... objArr) {
        if (f66989b) {
            Log.i(f66988a, m64709e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m64707c(String str, Object... objArr) {
        if (f66989b) {
            Log.w(f66988a, m64709e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m64708d(String str, Object... objArr) {
        if (f66989b) {
            Log.e(f66988a, m64709e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m64709e(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb2.append(String.format("[%s] ", str));
        if (objArr != null) {
            int length = objArr.length;
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= objArr.length) {
                    break;
                }
                sb2.append(m64703a(objArr[i10], objArr[i11]));
                if (i11 < length - 1) {
                    sb2.append(SystemInfoUtil.COMMA);
                }
                i10 += 2;
            }
            if (i10 == objArr.length - 1) {
                sb2.append(objArr[i10]);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m64704a(String str, Object... objArr) {
        if (f66989b) {
            Log.d(f66988a, m64709e(str, objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m64703a(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }
}
