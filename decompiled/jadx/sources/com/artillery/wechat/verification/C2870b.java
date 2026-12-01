package com.artillery.wechat.verification;

import java.util.concurrent.atomic.AtomicReference;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: com.artillery.wechat.verification.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2870b {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f13554a = new AtomicReference(null);

    /* JADX INFO: renamed from: a */
    public final void m12578a(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f13554a.set(interfaceC16556a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12579b() {
        InterfaceC16556a interfaceC16556a = (InterfaceC16556a) this.f13554a.getAndSet(null);
        if (interfaceC16556a == null) {
            return false;
        }
        interfaceC16556a.invoke();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m12577a() {
        this.f13554a.set(null);
    }
}
