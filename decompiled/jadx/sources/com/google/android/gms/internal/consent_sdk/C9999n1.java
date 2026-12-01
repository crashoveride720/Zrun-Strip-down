package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.n1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9999n1 implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f61971a;

    public C9999n1(InterfaceC10236yi interfaceC10236yi) {
        this.f61971a = interfaceC10236yi;
    }

    /* JADX INFO: renamed from: a */
    public static C9999n1 m59212a(InterfaceC10236yi interfaceC10236yi) {
        return new C9999n1(interfaceC10236yi);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo58863p() {
        return new C9979m1((Application) this.f61971a.mo58863p());
    }
}
