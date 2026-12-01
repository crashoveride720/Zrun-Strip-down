package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class ng2 extends vh0 {

    /* JADX INFO: renamed from: a */
    public final hf2 f53328a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ og2 f53329b;

    public /* synthetic */ ng2(og2 og2Var, hf2 hf2Var, byte[] bArr) {
        Objects.requireNonNull(og2Var);
        this.f53329b = og2Var;
        this.f53328a = hf2Var;
    }

    @Override // com.google.android.gms.internal.ads.wh0
    /* JADX INFO: renamed from: G */
    public final void mo53458G(InterfaceC19071a interfaceC19071a) throws RemoteException {
        this.f53329b.m53879d((View) BinderC19072b.m92463z0(interfaceC19071a));
        ((ug2) this.f53328a.f49244c).mo53492I0();
    }

    @Override // com.google.android.gms.internal.ads.wh0
    /* JADX INFO: renamed from: a */
    public final void mo53459a(zze zzeVar) throws RemoteException {
        ((ug2) this.f53328a.f49244c).mo53498a1(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.wh0
    /* JADX INFO: renamed from: n */
    public final void mo53460n(String str) throws RemoteException {
        ((ug2) this.f53328a.f49244c).mo53497V5(0, str);
    }

    @Override // com.google.android.gms.internal.ads.wh0
    /* JADX INFO: renamed from: x1 */
    public final void mo53461x1(vg0 vg0Var) throws RemoteException {
        this.f53329b.m53880e(vg0Var);
        ((ug2) this.f53328a.f49244c).mo53492I0();
    }
}
