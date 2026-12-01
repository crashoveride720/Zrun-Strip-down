package com.google.android.gms.internal.consent_sdk;

import com.umeng.analytics.pro.C11759a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ti */
/* JADX INFO: loaded from: classes4.dex */
public final class C10136ti implements InterfaceC10176vi {

    /* JADX INFO: renamed from: a */
    public InterfaceC10236yi f62128a;

    /* JADX INFO: renamed from: a */
    public static void m59360a(InterfaceC10236yi interfaceC10236yi, InterfaceC10236yi interfaceC10236yi2) {
        C10136ti c10136ti = (C10136ti) interfaceC10236yi;
        if (c10136ti.f62128a == null) {
            c10136ti.f62128a = interfaceC10236yi2;
        } else {
            C11759a0.m64510a();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final Object mo58863p() {
        InterfaceC10236yi interfaceC10236yi = this.f62128a;
        if (interfaceC10236yi != null) {
            return interfaceC10236yi.mo58863p();
        }
        C11759a0.m64510a();
        return null;
    }
}
