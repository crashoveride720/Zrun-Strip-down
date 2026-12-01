package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.o1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19414o1 extends C8908dw implements InterfaceC19426q1 {
    public C19414o1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // p680vd.InterfaceC19426q1
    /* JADX INFO: renamed from: W5 */
    public final void mo93459W5(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(1, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19426q1
    /* JADX INFO: renamed from: i */
    public final void mo93460i() throws RemoteException {
        m48402z0(5, m48399P());
    }

    @Override // p680vd.InterfaceC19426q1
    /* JADX INFO: renamed from: j */
    public final void mo93461j() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // p680vd.InterfaceC19426q1
    /* JADX INFO: renamed from: p */
    public final void mo93462p() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // p680vd.InterfaceC19426q1
    public final void zzc() throws RemoteException {
        m48402z0(3, m48399P());
    }
}
