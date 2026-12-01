package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.google.android.gms.ads.internal.client.zze;
import p680vd.AbstractBinderC19383j0;
import p680vd.InterfaceC19449u0;

/* JADX INFO: loaded from: classes4.dex */
public final class le3 extends AbstractBinderC19383j0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC19449u0 f51958a;

    /* JADX INFO: renamed from: b */
    public be3 f51959b;

    /* JADX INFO: renamed from: c */
    public String f51960c;

    public le3(InterfaceC19449u0 interfaceC19449u0, be3 be3Var, String str) {
        this.f51958a = interfaceC19449u0;
        this.f51959b = be3Var;
        this.f51960c = str;
    }

    @Override // p680vd.InterfaceC19389k0
    /* JADX INFO: renamed from: d5 */
    public final void mo52277d5(zze zzeVar) {
        be3 be3Var = this.f51959b;
        if (this.f51958a == null || be3Var == null) {
            return;
        }
        String string = zzeVar.zzb().toString();
        String str = this.f51960c;
        StringBuilder sb2 = new StringBuilder(string.length() + 57 + String.valueOf(str).length());
        sb2.append("Failed to load interstitial ad with error: ");
        sb2.append(string);
        sb2.append(" for ad unit: ");
        sb2.append(str);
        C0195o.m907f(sb2.toString());
        ((bf3) be3Var).f44438b.m53864i(zzeVar);
        this.f51958a = null;
        this.f51959b = null;
        this.f51960c = null;
    }

    @Override // p680vd.InterfaceC19389k0
    /* JADX INFO: renamed from: k */
    public final void mo52278k() {
        be3 be3Var = this.f51959b;
        InterfaceC19449u0 interfaceC19449u0 = this.f51958a;
        if (interfaceC19449u0 == null || be3Var == null) {
            return;
        }
        be3Var.m46931a(interfaceC19449u0);
        this.f51958a = null;
        this.f51959b = null;
        this.f51960c = null;
    }
}
