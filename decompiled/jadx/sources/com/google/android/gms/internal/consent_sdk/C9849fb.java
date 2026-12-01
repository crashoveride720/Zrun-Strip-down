package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.fb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9849fb implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f61759a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10236yi f61760b;

    public C9849fb(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2) {
        this.f61759a = interfaceC10236yi;
        this.f61760b = interfaceC10236yi2;
    }

    /* JADX INFO: renamed from: a */
    public static C9849fb m58998a(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2) {
        return new C9849fb(interfaceC10236yi, interfaceC10236yi2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo58863p() {
        return new C9827ea((Application) this.f61759a.mo58863p(), (C9997n) this.f61760b.mo58863p());
    }
}
