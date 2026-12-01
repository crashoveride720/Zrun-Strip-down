package com.baidu.navisdk.util.worker.loop;

import android.os.Message;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.loop.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7428c implements InterfaceC7430e {

    /* JADX INFO: renamed from: b */
    public static final String f35607b = "c";

    /* JADX INFO: renamed from: c */
    private static C7428c f35608c;

    /* JADX INFO: renamed from: d */
    private static final Object f35609d = new Object();

    /* JADX INFO: renamed from: a */
    private InterfaceC7430e f35610a = null;

    private C7428c() {
    }

    /* JADX INFO: renamed from: a */
    public static C7428c m39138a() {
        if (f35608c == null) {
            synchronized (f35609d) {
                try {
                    if (f35608c == null) {
                        f35608c = new C7428c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35608c;
    }

    /* JADX INFO: renamed from: b */
    private void m39140b(InterfaceC7430e interfaceC7430e) {
        if (this.f35610a != null) {
            LogUtil.m37974e(f35607b, "setFramework() framework is not null.");
        } else if (interfaceC7430e == null) {
            LogUtil.m37974e(f35607b, "setFramework() framework is null.");
        } else {
            this.f35610a = interfaceC7430e;
        }
    }

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: c */
    public void mo18729c(Message message) {
        if (message == null) {
            LogUtil.m37974e(f35607b, "markFinish() message is null.");
            return;
        }
        InterfaceC7430e interfaceC7430e = this.f35610a;
        if (interfaceC7430e != null) {
            interfaceC7430e.mo18729c(message);
        } else {
            LogUtil.m37974e(f35607b, "markFinish() framework is null.");
        }
    }

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: b */
    public void mo18728b(Message message) {
        InterfaceC7430e interfaceC7430e = this.f35610a;
        if (interfaceC7430e != null) {
            interfaceC7430e.mo18728b(message);
        } else {
            LogUtil.m37974e(f35607b, "markSubmit() framework is null.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39139a(InterfaceC7430e interfaceC7430e) {
        m39138a().m39140b(interfaceC7430e);
    }

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: a */
    public void mo18727a(Runnable runnable) {
        if (runnable == null) {
            LogUtil.m37974e(f35607b, "runInLooperBuffer() runnable is null.");
            return;
        }
        InterfaceC7430e interfaceC7430e = this.f35610a;
        if (interfaceC7430e != null) {
            interfaceC7430e.mo18727a(runnable);
        } else {
            LogUtil.m37974e(f35607b, "runInLooperBuffer() framework is null.");
        }
    }

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: a */
    public void mo18726a(Message message) {
        if (message == null) {
            LogUtil.m37974e(f35607b, "markRunning() message is null.");
            return;
        }
        InterfaceC7430e interfaceC7430e = this.f35610a;
        if (interfaceC7430e != null) {
            interfaceC7430e.mo18726a(message);
        } else {
            LogUtil.m37974e(f35607b, "markRunning() framework is null.");
        }
    }
}
