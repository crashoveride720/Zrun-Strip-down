package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ui */
/* JADX INFO: loaded from: classes4.dex */
public final class C10156ui implements InterfaceC10236yi {

    /* JADX INFO: renamed from: c */
    public static final Object f62140c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10236yi f62141a;

    /* JADX INFO: renamed from: b */
    public volatile Object f62142b = f62140c;

    public C10156ui(InterfaceC10236yi interfaceC10236yi) {
        this.f62141a = interfaceC10236yi;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10236yi m59381a(InterfaceC10236yi interfaceC10236yi) {
        return interfaceC10236yi instanceof C10156ui ? interfaceC10236yi : new C10156ui(interfaceC10236yi);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Object m59382b() {
        try {
            Object obj = this.f62142b;
            Object obj2 = f62140c;
            if (obj != obj2) {
                return obj;
            }
            Object objMo58863p = this.f62141a.mo58863p();
            Object obj3 = this.f62142b;
            if (obj3 != obj2 && obj3 != objMo58863p) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo58863p + ". This is likely due to a circular dependency.");
            }
            this.f62142b = objMo58863p;
            this.f62141a = null;
            return objMo58863p;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10256zi
    /* JADX INFO: renamed from: p */
    public final Object mo58863p() {
        Object obj = this.f62142b;
        return obj == f62140c ? m59382b() : obj;
    }
}
