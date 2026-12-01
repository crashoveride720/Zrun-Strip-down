package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class ge3 extends AbstractBinderC9283ny {

    /* JADX INFO: renamed from: a */
    public be3 f48295a;

    /* JADX INFO: renamed from: b */
    public String f48296b;

    public ge3(be3 be3Var, String str) {
        this.f48295a = be3Var;
        this.f48296b = str;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: Z */
    public final void mo49698Z(zze zzeVar) {
        be3 be3Var = this.f48295a;
        if (be3Var == null) {
            return;
        }
        String string = zzeVar.zzb().toString();
        String str = this.f48296b;
        StringBuilder sb2 = new StringBuilder(string.length() + 60 + String.valueOf(str).length());
        sb2.append("Failed to load app open ad with error parcel: ");
        sb2.append(string);
        sb2.append(" for ad unit: ");
        sb2.append(str);
        C0195o.m907f(sb2.toString());
        ((bf3) be3Var).f44438b.m53864i(zzeVar);
        this.f48295a = null;
        this.f48296b = null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: b */
    public final void mo49699b(int i10) {
        this.f48295a = null;
        this.f48296b = null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: z1 */
    public final void mo49700z1(InterfaceC9208ly interfaceC9208ly) {
        be3 be3Var = this.f48295a;
        if (be3Var == null) {
            return;
        }
        be3Var.m46931a(interfaceC9208ly);
        this.f48295a = null;
        this.f48296b = null;
    }
}
