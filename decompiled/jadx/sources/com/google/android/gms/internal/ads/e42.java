package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p680vd.AbstractBinderC19365g0;

/* JADX INFO: loaded from: classes4.dex */
public final class e42 extends AbstractBinderC19365g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ y32 f46721a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ f42 f46722b;

    public e42(f42 f42Var, y32 y32Var) {
        this.f46721a = y32Var;
        Objects.requireNonNull(f42Var);
        this.f46722b = f42Var;
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: G0 */
    public final void mo48515G0() throws RemoteException {
        this.f46721a.m58107g(this.f46722b.m49051b());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: H0 */
    public final void mo48516H0() {
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: L0 */
    public final void mo48517L0() {
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: Z */
    public final void mo48518Z(zze zzeVar) throws RemoteException {
        this.f46721a.m58106f(this.f46722b.m49051b(), zzeVar.zza);
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: b */
    public final void mo48519b(int i10) throws RemoteException {
        this.f46721a.m58106f(this.f46722b.m49051b(), i10);
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: e */
    public final void mo48520e() throws RemoteException {
        this.f46721a.m58108h(this.f46722b.m49051b());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: i */
    public final void mo48521i() throws RemoteException {
        this.f46721a.m58105e(this.f46722b.m49051b());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: j */
    public final void mo48522j() {
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: k */
    public final void mo48523k() throws RemoteException {
        this.f46721a.m58109i(this.f46722b.m49051b());
    }
}
