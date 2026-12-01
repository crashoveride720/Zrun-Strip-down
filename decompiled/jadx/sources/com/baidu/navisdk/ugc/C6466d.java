package com.baidu.navisdk.ugc;

import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6466d {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f29849a = false;

    /* JADX INFO: renamed from: a */
    public static void m31543a(boolean z10) {
        f29849a = z10;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_External", "setIsUserOperating: " + f29849a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m31544a() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_External", "isUserOperating: " + f29849a);
        }
        return f29849a;
    }
}
