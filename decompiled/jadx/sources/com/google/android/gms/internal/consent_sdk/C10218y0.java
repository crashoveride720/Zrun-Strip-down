package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.y0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10218y0 implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f62186a;

    public C10218y0(InterfaceC10236yi interfaceC10236yi) {
        this.f62186a = interfaceC10236yi;
    }

    /* JADX INFO: renamed from: a */
    public static C10218y0 m59459a(InterfaceC10236yi interfaceC10236yi) {
        return new C10218y0(interfaceC10236yi);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo58863p() {
        return new C10178w0((Application) this.f62186a.mo58863p());
    }
}
