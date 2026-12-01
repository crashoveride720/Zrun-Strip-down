package com.baidu.sec.privacy.p232f;

import com.baidu.sec.privacy.p228b.C7963b;

/* JADX INFO: renamed from: com.baidu.sec.privacy.f.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7977g {
    /* JADX INFO: renamed from: a */
    public static String m42817a(String str, String str2) {
        try {
            Class clsMo42678a = C7963b.m42681a(C7963b.m42680a()).mo42678a(C7977g.class.getClassLoader(), "android.os.SystemProperties");
            return clsMo42678a == null ? str2 : (String) clsMo42678a.getMethod("get", String.class).invoke(clsMo42678a, str);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return str2;
        }
    }
}
