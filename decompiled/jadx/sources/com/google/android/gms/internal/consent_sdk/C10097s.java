package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.s */
/* JADX INFO: loaded from: classes4.dex */
public final class C10097s implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f62050a;

    public C10097s(InterfaceC10236yi interfaceC10236yi) {
        this.f62050a = interfaceC10236yi;
    }

    /* JADX INFO: renamed from: a */
    public static C10097s m59341a(InterfaceC10236yi interfaceC10236yi) {
        return new C10097s(interfaceC10236yi);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo58863p() {
        return new C10077r((Application) this.f62050a.mo58863p());
    }
}
