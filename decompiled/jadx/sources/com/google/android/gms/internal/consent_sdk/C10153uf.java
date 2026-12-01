package com.google.android.gms.internal.consent_sdk;

import p278d8.C13026c;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.uf */
/* JADX INFO: loaded from: classes4.dex */
public final class C10153uf implements InterfaceC9750ah {

    /* JADX INFO: renamed from: a */
    public static final C10153uf f62137a = new C10153uf();

    /* JADX INFO: renamed from: c */
    public static C10153uf m59380c() {
        return f62137a;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9750ah
    /* JADX INFO: renamed from: a */
    public final InterfaceC10254zg mo58880a(Class cls) {
        if (!AbstractC10233yf.class.isAssignableFrom(cls)) {
            C16412h0.m82600a("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (InterfaceC10254zg) AbstractC10233yf.m59474l(cls.asSubclass(AbstractC10233yf.class)).mo58869h(3, null, null);
        } catch (Exception e10) {
            C13026c.m70180a("Unable to get message info for ".concat(cls.getName()), e10);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9750ah
    /* JADX INFO: renamed from: b */
    public final boolean mo58881b(Class cls) {
        return AbstractC10233yf.class.isAssignableFrom(cls);
    }
}
