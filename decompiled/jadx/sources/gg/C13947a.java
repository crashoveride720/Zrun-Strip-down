package gg;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import bf.C1589a;
import bf.C1591c;

/* JADX INFO: renamed from: gg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C13947a extends C1589a implements InterfaceC13949c {
    public C13947a(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.hsdp.protocol.IHpoaService");
    }

    @Override // gg.InterfaceC13949c
    /* JADX INFO: renamed from: R */
    public final void mo73778R(Bundle bundle) throws RemoteException {
        Parcel parcelM8278P = m8278P();
        C1591c.m8283c(parcelM8278P, bundle);
        m8279X(2, parcelM8278P);
    }

    @Override // gg.InterfaceC13949c
    /* JADX INFO: renamed from: U */
    public final void mo73779U(Bundle bundle) throws RemoteException {
        Parcel parcelM8278P = m8278P();
        C1591c.m8283c(parcelM8278P, bundle);
        m8279X(3, parcelM8278P);
    }

    @Override // gg.InterfaceC13949c
    /* JADX INFO: renamed from: o4 */
    public final void mo73780o4(Bundle bundle, InterfaceC13951e interfaceC13951e) throws RemoteException {
        Parcel parcelM8278P = m8278P();
        C1591c.m8283c(parcelM8278P, bundle);
        C1591c.m8284d(parcelM8278P, interfaceC13951e);
        m8279X(1, parcelM8278P);
    }
}
