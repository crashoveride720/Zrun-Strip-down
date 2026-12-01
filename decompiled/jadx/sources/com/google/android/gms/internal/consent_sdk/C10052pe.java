package com.google.android.gms.internal.consent_sdk;

import java.util.Objects;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.pe */
/* JADX INFO: loaded from: classes4.dex */
public final class C10052pe extends AbstractC10072qe {

    /* JADX INFO: renamed from: a */
    public int f62015a;

    /* JADX INFO: renamed from: b */
    public final int f62016b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC10192we f62017c;

    public C10052pe(AbstractC10192we abstractC10192we) {
        Objects.requireNonNull(abstractC10192we);
        this.f62017c = abstractC10192we;
        this.f62015a = 0;
        this.f62016b = abstractC10192we.mo59323h();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f62015a < this.f62016b;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10112se
    /* JADX INFO: renamed from: k */
    public final byte mo59250k() {
        int i10 = this.f62015a;
        if (i10 < this.f62016b) {
            this.f62015a = i10 + 1;
            return this.f62017c.mo59322g(i10);
        }
        C18109a0.m88300a();
        return (byte) 0;
    }
}
