package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import p680vd.InterfaceC19326a;
import p680vd.InterfaceC19353e0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class zm2 implements InterfaceC19326a, gn1 {

    /* JADX INFO: renamed from: a */
    public InterfaceC19353e0 f61178a;

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final synchronized void mo45060B() {
        InterfaceC19353e0 interfaceC19353e0 = this.f61178a;
        if (interfaceC19353e0 != null) {
            try {
                interfaceC19353e0.mo93476k();
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m908g("Remote Exception at onAdClicked.", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final synchronized void mo47612E() {
        InterfaceC19353e0 interfaceC19353e0 = this.f61178a;
        if (interfaceC19353e0 != null) {
            try {
                interfaceC19353e0.mo93476k();
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m908g("Remote Exception at onPhysicalClick.", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final synchronized void mo47621T() {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m58732a(InterfaceC19353e0 interfaceC19353e0) {
        this.f61178a = interfaceC19353e0;
    }
}
