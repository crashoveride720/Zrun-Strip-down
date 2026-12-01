package com.baidu.navisdk.util.http.center;

import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.center.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7328b implements InterfaceC7337k {

    /* JADX INFO: renamed from: b */
    public static final String f35019b = "b";

    /* JADX INFO: renamed from: c */
    private static C7328b f35020c;

    /* JADX INFO: renamed from: d */
    private static final Object f35021d = new Object();

    /* JADX INFO: renamed from: a */
    private InterfaceC7337k f35022a = null;

    private C7328b() {
    }

    /* JADX INFO: renamed from: a */
    public static void m38538a(InterfaceC7337k interfaceC7337k) {
        if (f35020c == null) {
            synchronized (f35021d) {
                try {
                    if (f35020c == null) {
                        f35020c = new C7328b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (interfaceC7337k != null) {
            f35020c.m38539b(interfaceC7337k);
            LogUtil.m37974e(f35019b, "use the outer http cetner.");
        } else {
            f35020c.m38539b(C7335i.m38581a());
            LogUtil.m37974e(f35019b, "use the inner http cetner.");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m38539b(InterfaceC7337k interfaceC7337k) {
        if (interfaceC7337k == null) {
            LogUtil.m37974e(f35019b, "setHttpCenter() http center is null !!!");
        } else if (this.f35022a != null) {
            LogUtil.m37974e(f35019b, "setHttpCenter() return for cur http center is not null !!!");
        } else {
            this.f35022a = interfaceC7337k;
        }
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    @Deprecated
    /* JADX INFO: renamed from: b */
    public void mo18694b(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e) {
        InterfaceC7337k interfaceC7337k = this.f35022a;
        if (interfaceC7337k != null) {
            interfaceC7337k.mo18694b(str, map, interfaceC7338l, c7331e);
        } else {
            LogUtil.m37974e(f35019b, "post() the http center is null.");
        }
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: b */
    public void mo18693b(C7332f c7332f) {
        InterfaceC7337k interfaceC7337k = this.f35022a;
        if (interfaceC7337k != null) {
            interfaceC7337k.mo18693b(c7332f);
        } else {
            LogUtil.m37974e(f35019b, "post() the http center is null.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7337k m38537a() {
        if (f35020c == null) {
            synchronized (f35021d) {
                try {
                    if (f35020c == null) {
                        f35020c = new C7328b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35020c;
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    @Deprecated
    /* JADX INFO: renamed from: a */
    public void mo18692a(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e) {
        InterfaceC7337k interfaceC7337k = this.f35022a;
        if (interfaceC7337k != null) {
            interfaceC7337k.mo18692a(str, map, interfaceC7338l, c7331e);
        } else {
            LogUtil.m37974e(f35019b, "get() the http center is null.");
        }
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: a */
    public void mo18691a(C7332f c7332f) {
        InterfaceC7337k interfaceC7337k = this.f35022a;
        if (interfaceC7337k != null) {
            interfaceC7337k.mo18691a(c7332f);
        } else {
            LogUtil.m37974e(f35019b, "get() the http center is null.");
        }
    }
}
