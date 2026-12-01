package com.baidu.navisdk.framework.vmsr;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.t */
/* JADX INFO: loaded from: classes2.dex */
public class C4800t {
    /* JADX INFO: renamed from: a */
    public static boolean m21664a(C4791k[] c4791kArr, int i10) {
        int length = c4791kArr.length;
        for (int i11 = length - 1; i11 >= length - i10; i11--) {
            C4791k c4791k = c4791kArr[i11];
            if (c4791k.f22622c <= 4 || c4791k.f22621b >= 30.0f || c4791k.f22620a < 3.0f) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21665b(float f10) {
        return f10 > 0.5f;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m21666c(float f10) {
        return Math.round(f10) >= 0 && f10 <= 10.0f;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21667d(float f10) {
        return Math.round(f10) >= 0 && f10 <= 3.6f;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21663a(float f10) {
        return Math.round(f10) == -1;
    }
}
