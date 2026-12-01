package com.baidu.navisdk.framework.data;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.data.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4669b {

    /* JADX INFO: renamed from: a */
    private final Object f22310a;

    public C4669b(String str, Object obj) {
        this.f22310a = obj;
    }

    /* JADX INFO: renamed from: a */
    public <T> T m21123a() {
        T t10 = (T) this.f22310a;
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    /* JADX INFO: renamed from: a */
    public <T> T m21124a(T t10) {
        T t11 = (T) this.f22310a;
        return t11 == null ? t10 : t11;
    }
}
