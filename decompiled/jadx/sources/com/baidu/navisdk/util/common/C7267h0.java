package com.baidu.navisdk.util.common;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.h0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7267h0 {
    /* JADX INFO: renamed from: a */
    public static <T> T m38095a(T t10, Object obj) {
        if (t10 == null && LogUtil.LOGGABLE) {
            LogUtil.m37974e("Preconditions", "checkNotNull --> reference = " + t10 + ", errorMessage = " + obj);
            LogUtil.printException(String.valueOf(obj), new NullPointerException(String.valueOf(obj)));
        }
        return t10;
    }
}
