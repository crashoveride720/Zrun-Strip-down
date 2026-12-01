package com.baidu.navisdk.util.http.center;

import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.center.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7335i implements InterfaceC7337k {

    /* JADX INFO: renamed from: a */
    private static InterfaceC7337k f35047a;

    /* JADX INFO: renamed from: b */
    private static final Object f35048b = new Object();

    private C7335i() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7337k m38581a() {
        if (f35047a == null) {
            synchronized (f35048b) {
                try {
                    if (f35047a == null) {
                        f35047a = new C7335i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35047a;
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: b */
    public void mo18694b(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e) {
        if (c7331e == null) {
            new C7331e();
        }
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: b */
    public void mo18693b(C7332f c7332f) {
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: a */
    public void mo18691a(C7332f c7332f) {
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: a */
    public void mo18692a(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e) {
        if (c7331e == null) {
            new C7331e();
        }
    }
}
