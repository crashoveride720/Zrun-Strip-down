package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class by1 implements zb0 {

    /* JADX INFO: renamed from: a */
    public final zf1 f44798a;

    /* JADX INFO: renamed from: b */
    public final zzcdf f44799b;

    /* JADX INFO: renamed from: c */
    public final String f44800c;

    /* JADX INFO: renamed from: d */
    public final String f44801d;

    public by1(zf1 zf1Var, z43 z43Var) {
        this.f44798a = zf1Var;
        this.f44799b = z43Var.f60763l;
        this.f44800c = z43Var.f60759j;
        this.f44801d = z43Var.f60761k;
    }

    @Override // com.google.android.gms.internal.ads.zb0
    /* JADX INFO: renamed from: k */
    public final void mo47390k() {
        this.f44798a.m58694t1();
    }

    @Override // com.google.android.gms.internal.ads.zb0
    /* JADX INFO: renamed from: t */
    public final void mo47391t(zzcdf zzcdfVar) {
        int i10;
        String str;
        zzcdf zzcdfVar2 = this.f44799b;
        if (zzcdfVar2 != null) {
            zzcdfVar = zzcdfVar2;
        }
        if (zzcdfVar != null) {
            str = zzcdfVar.zza;
            i10 = zzcdfVar.zzb;
        } else {
            i10 = 1;
            str = "";
        }
        this.f44798a.m58695u1(new jm0(str, i10), this.f44800c, this.f44801d);
    }

    @Override // com.google.android.gms.internal.ads.zb0
    public final void zzc() {
        this.f44798a.m58691G0();
    }
}
