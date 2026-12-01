package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class h42 extends kn0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ j42 f49085a;

    public h42(j42 j42Var) {
        Objects.requireNonNull(j42Var);
        this.f49085a = j42Var;
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: a */
    public final void mo50163a(zze zzeVar) throws RemoteException {
        j42 j42Var = this.f49085a;
        j42Var.m51102c().m58112l(j42Var.m51101b(), zzeVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: c */
    public final void mo50164c(int i10) throws RemoteException {
        j42 j42Var = this.f49085a;
        j42Var.m51102c().m58112l(j42Var.m51101b(), i10);
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: i */
    public final void mo50165i() throws RemoteException {
        j42 j42Var = this.f49085a;
        j42Var.m51102c().m58111k(j42Var.m51101b());
    }
}
