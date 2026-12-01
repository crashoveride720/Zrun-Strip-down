package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.q */
/* JADX INFO: loaded from: classes4.dex */
public final class C10057q implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f62021a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10236yi f62022b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10236yi f62023c;

    public C10057q(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2, InterfaceC10236yi interfaceC10236yi3, InterfaceC10236yi interfaceC10236yi4) {
        this.f62021a = interfaceC10236yi;
        this.f62022b = interfaceC10236yi2;
        this.f62023c = interfaceC10236yi3;
    }

    /* JADX INFO: renamed from: b */
    public static C10057q m59284b(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2, InterfaceC10236yi interfaceC10236yi3, InterfaceC10236yi interfaceC10236yi4) {
        return new C10057q(interfaceC10236yi, interfaceC10236yi2, interfaceC10236yi3, interfaceC10236yi4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C10037p mo58863p() {
        return new C10037p((Application) this.f62021a.mo58863p(), (C10077r) this.f62022b.mo58863p(), (C9827ea) this.f62023c.mo58863p(), C10217y.m59458a());
    }
}
