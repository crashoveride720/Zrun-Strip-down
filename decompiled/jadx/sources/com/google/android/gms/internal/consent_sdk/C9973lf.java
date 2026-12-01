package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.lf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9973lf implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f61916a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10236yi f61917b;

    public C9973lf(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2) {
        this.f61916a = interfaceC10236yi;
        this.f61917b = interfaceC10236yi2;
    }

    /* JADX INFO: renamed from: b */
    public static C9973lf m59186b(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2) {
        return new C9973lf(interfaceC10236yi, interfaceC10236yi2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C9871gc mo58863p() {
        return new C9871gc((Application) this.f61916a.mo58863p(), (C10077r) this.f61917b.mo58863p());
    }
}
