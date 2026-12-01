package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.o */
/* JADX INFO: loaded from: classes4.dex */
public final class C10017o implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f61979a;

    public C10017o(InterfaceC10236yi interfaceC10236yi) {
        this.f61979a = interfaceC10236yi;
    }

    /* JADX INFO: renamed from: a */
    public static C10017o m59223a(InterfaceC10236yi interfaceC10236yi) {
        return new C10017o(interfaceC10236yi);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo58863p() {
        return new C9997n((Application) this.f61979a.mo58863p());
    }
}
