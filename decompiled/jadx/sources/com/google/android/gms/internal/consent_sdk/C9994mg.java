package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.mg */
/* JADX INFO: loaded from: classes4.dex */
public class C9994mg {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9792ch f61935a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC10192we f61936b;

    /* JADX INFO: renamed from: a */
    public final int m59199a() {
        if (this.f61936b != null) {
            return ((C10152ue) this.f61936b).f62136c.length;
        }
        if (this.f61935a != null) {
            return this.f61935a.mo58938O0();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC10192we m59200b() {
        if (this.f61936b != null) {
            return this.f61936b;
        }
        synchronized (this) {
            try {
                if (this.f61936b != null) {
                    return this.f61936b;
                }
                if (this.f61935a == null) {
                    this.f61936b = AbstractC10192we.f62167b;
                } else {
                    this.f61936b = this.f61935a.mo58937J0();
                }
                return this.f61936b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC9792ch m59201c(InterfaceC9792ch interfaceC9792ch) {
        InterfaceC9792ch interfaceC9792ch2 = this.f61935a;
        this.f61936b = null;
        this.f61935a = interfaceC9792ch;
        return interfaceC9792ch2;
    }
}
