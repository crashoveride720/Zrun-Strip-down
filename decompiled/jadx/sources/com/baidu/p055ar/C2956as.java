package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.as */
/* JADX INFO: loaded from: classes.dex */
public class C2956as {
    /* JADX INFO: renamed from: a */
    public static int m13014a(Object obj, int i10) {
        if (obj != null) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof Float) {
                return ((Float) obj).intValue();
            }
            if (obj instanceof String) {
                try {
                    return Integer.parseInt((String) obj);
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static long m13015a(Object obj, long j10) {
        if (obj != null) {
            if ((obj instanceof Long) || (obj instanceof Float)) {
                return ((Long) obj).longValue();
            }
            if (obj instanceof String) {
                try {
                    return Long.parseLong((String) obj);
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: a */
    public static String m13016a(Object obj, String str) {
        return obj != null ? String.valueOf(obj) : str;
    }
}
