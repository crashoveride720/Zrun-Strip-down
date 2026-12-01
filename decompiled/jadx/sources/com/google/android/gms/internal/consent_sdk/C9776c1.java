package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.c1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9776c1 implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f61673a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10236yi f61674b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10236yi f61675c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC10236yi f61676d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC10236yi f61677e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC10236yi f61678f;

    public C9776c1(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2, InterfaceC10236yi interfaceC10236yi3, InterfaceC10236yi interfaceC10236yi4, InterfaceC10236yi interfaceC10236yi5, InterfaceC10236yi interfaceC10236yi6, InterfaceC10236yi interfaceC10236yi7, InterfaceC10236yi interfaceC10236yi8) {
        this.f61673a = interfaceC10236yi;
        this.f61674b = interfaceC10236yi2;
        this.f61675c = interfaceC10236yi5;
        this.f61676d = interfaceC10236yi6;
        this.f61677e = interfaceC10236yi7;
        this.f61678f = interfaceC10236yi8;
    }

    /* JADX INFO: renamed from: b */
    public static C9776c1 m58923b(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2, InterfaceC10236yi interfaceC10236yi3, InterfaceC10236yi interfaceC10236yi4, InterfaceC10236yi interfaceC10236yi5, InterfaceC10236yi interfaceC10236yi6, InterfaceC10236yi interfaceC10236yi7, InterfaceC10236yi interfaceC10236yi8) {
        return new C9776c1(interfaceC10236yi, interfaceC10236yi2, interfaceC10236yi3, interfaceC10236yi4, interfaceC10236yi5, interfaceC10236yi6, interfaceC10236yi7, interfaceC10236yi8);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C9755b1 mo58863p() {
        return new C9755b1((Application) this.f61673a.mo58863p(), (C10178w0) this.f61674b.mo58863p(), C10177w.m59424a(), C10217y.m59458a(), (C10240z2) this.f61675c.mo58863p(), ((C10057q) this.f61676d).mo58863p(), (C9859g0) this.f61677e.mo58863p(), (C10077r) this.f61678f.mo58863p());
    }
}
