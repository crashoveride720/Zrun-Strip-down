package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19359f0 extends C8908dw implements InterfaceC19371h0 {
    public C19359f0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: G0 */
    public final void mo48515G0() throws RemoteException {
        m48402z0(5, m48399P());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: H0 */
    public final void mo48516H0() throws RemoteException {
        m48402z0(9, m48399P());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: L0 */
    public final void mo48517L0() throws RemoteException {
        m48402z0(7, m48399P());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: Z */
    public final void mo48518Z(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(8, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: b */
    public final void mo48519b(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(2, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: e */
    public final void mo48520e() throws RemoteException {
        m48402z0(6, m48399P());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: i */
    public final void mo48521i() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: j */
    public final void mo48522j() throws RemoteException {
        m48402z0(3, m48399P());
    }

    @Override // p680vd.InterfaceC19371h0
    /* JADX INFO: renamed from: k */
    public final void mo48523k() throws RemoteException {
        m48402z0(1, m48399P());
    }
}
