package com.baidu.p057b.p058a;

import com.baidu.p057b.p060c.p061a.C3545c;
import com.baidu.p057b.p060c.p061a.C3549g;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.b.a.e */
/* JADX INFO: loaded from: classes.dex */
public class C3523e {
    /* JADX INFO: renamed from: a */
    public static String m15278a(byte[] bArr) throws Exception {
        byte[] bArrM15392a = C3549g.m15392a();
        return new String(C3545c.m15376a(bArrM15392a, bArrM15392a, bArr));
    }

    /* JADX INFO: renamed from: com.baidu.b.a.e$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(Throwable th2) {
            super(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Method m15279a(Class cls, String str, Class[] clsArr) throws NoSuchMethodException {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
