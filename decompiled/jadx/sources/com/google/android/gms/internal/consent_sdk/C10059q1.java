package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.q1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10059q1 implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10236yi f62026a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10236yi f62027b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10236yi f62028c;

    public C10059q1(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2, InterfaceC10236yi interfaceC10236yi3, InterfaceC10236yi interfaceC10236yi4, InterfaceC10236yi interfaceC10236yi5) {
        this.f62026a = interfaceC10236yi;
        this.f62027b = interfaceC10236yi2;
        this.f62028c = interfaceC10236yi4;
    }

    /* JADX INFO: renamed from: a */
    public static C10059q1 m59286a(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2, InterfaceC10236yi interfaceC10236yi3, InterfaceC10236yi interfaceC10236yi4, InterfaceC10236yi interfaceC10236yi5) {
        return new C10059q1(interfaceC10236yi, interfaceC10236yi2, interfaceC10236yi3, interfaceC10236yi4, interfaceC10236yi5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo58863p() {
        return new C10039p1((C9816e) this.f62026a.mo58863p(), (Application) this.f62027b.mo58863p(), C10217y.m59458a(), (C9979m1) this.f62028c.mo58863p(), Boolean.FALSE.booleanValue());
    }
}
