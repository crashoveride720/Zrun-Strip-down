package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19377i0 extends C8908dw implements InterfaceC19389k0 {
    public C19377i0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // p680vd.InterfaceC19389k0
    /* JADX INFO: renamed from: d5 */
    public final void mo52277d5(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(2, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19389k0
    /* JADX INFO: renamed from: k */
    public final void mo52278k() throws RemoteException {
        m48402z0(1, m48399P());
    }
}
