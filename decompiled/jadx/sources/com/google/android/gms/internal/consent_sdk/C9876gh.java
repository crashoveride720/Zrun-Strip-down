package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.gh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9876gh implements InterfaceC10015nh {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9792ch f61813a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9793ci f61814b;

    /* JADX INFO: renamed from: c */
    public final boolean f61815c;

    /* JADX INFO: renamed from: d */
    public final AbstractC10013nf f61816d;

    public C9876gh(AbstractC9793ci abstractC9793ci, AbstractC10013nf abstractC10013nf, InterfaceC9792ch interfaceC9792ch) {
        this.f61814b = abstractC9793ci;
        this.f61815c = interfaceC9792ch instanceof AbstractC10193wf;
        this.f61816d = abstractC10013nf;
        this.f61813a = interfaceC9792ch;
    }

    /* JADX INFO: renamed from: h */
    public static C9876gh m59099h(AbstractC9793ci abstractC9793ci, AbstractC10013nf abstractC10013nf, InterfaceC9792ch interfaceC9792ch) {
        return new C9876gh(abstractC9793ci, abstractC10013nf, interfaceC9792ch);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: a */
    public final int mo59020a(Object obj) {
        int iM58963b = ((AbstractC10233yf) obj).zzc.m58963b();
        return this.f61815c ? iM58963b + ((AbstractC10193wf) obj).zzb.m59334d() : iM58963b;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: b */
    public final int mo59021b(Object obj) {
        int iHashCode = ((AbstractC10233yf) obj).zzc.hashCode();
        return this.f61815c ? (iHashCode * 53) + ((AbstractC10193wf) obj).zzb.f62044a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: c */
    public final void mo59022c(Object obj, Object obj2) {
        C10055ph.m59278u(this.f61814b, obj, obj2);
        if (this.f61815c) {
            C10055ph.m59277t(this.f61816d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: d */
    public final void mo59023d(Object obj) {
        this.f61814b.mo58941a(obj);
        this.f61816d.mo59221a(obj);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: e */
    public final boolean mo59024e(Object obj, Object obj2) {
        if (!((AbstractC10233yf) obj).zzc.equals(((AbstractC10233yf) obj2).zzc)) {
            return false;
        }
        if (this.f61815c) {
            return ((AbstractC10193wf) obj).zzb.equals(((AbstractC10193wf) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: f */
    public final void mo59025f(Object obj, InterfaceC10056pi interfaceC10056pi) throws IOException {
        Iterator itM59335f = ((AbstractC10193wf) obj).zzb.m59335f();
        while (itM59335f.hasNext()) {
            Map.Entry entry = (Map.Entry) itM59335f.next();
            InterfaceC10073qf interfaceC10073qf = (InterfaceC10073qf) entry.getKey();
            if (interfaceC10073qf.zzc() != EnumC10036oi.MESSAGE || interfaceC10073qf.mo59291i() || interfaceC10073qf.mo59292j()) {
                C18248r0.m88772a("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof C9895hg) {
                interfaceC10056pi.mo59066E(interfaceC10073qf.mo59293k(), ((C9895hg) entry).m59114a().m59200b());
            } else {
                interfaceC10056pi.mo59066E(interfaceC10073qf.mo59293k(), entry.getValue());
            }
        }
        ((AbstractC10233yf) obj).zzc.m58967h(interfaceC10056pi);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: g */
    public final boolean mo59026g(Object obj) {
        return ((AbstractC10193wf) obj).zzb.m59338j();
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    public final Object zzc() {
        InterfaceC9792ch interfaceC9792ch = this.f61813a;
        return interfaceC9792ch instanceof AbstractC10233yf ? ((AbstractC10233yf) interfaceC9792ch).m59485n() : interfaceC9792ch.mo58940m().mo58922J0();
    }
}
