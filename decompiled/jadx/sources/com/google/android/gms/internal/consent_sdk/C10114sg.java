package com.google.android.gms.internal.consent_sdk;

import p614rp.C18237m;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.sg */
/* JADX INFO: loaded from: classes4.dex */
public final class C10114sg implements InterfaceC9750ah {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9750ah[] f62110a;

    public C10114sg(InterfaceC9750ah... interfaceC9750ahArr) {
        this.f62110a = interfaceC9750ahArr;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9750ah
    /* JADX INFO: renamed from: a */
    public final InterfaceC10254zg mo58880a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC9750ah interfaceC9750ah = this.f62110a[i10];
            if (interfaceC9750ah.mo58881b(cls)) {
                return interfaceC9750ah.mo58880a(cls);
            }
        }
        C18237m.m88688a("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9750ah
    /* JADX INFO: renamed from: b */
    public final boolean mo58881b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f62110a[i10].mo58881b(cls)) {
                return true;
            }
        }
        return false;
    }
}
