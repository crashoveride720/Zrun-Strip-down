package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfp;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.z0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19479z0 extends C8908dw implements InterfaceC19328a1 {
    public C19479z0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloadCallback");
    }

    @Override // p680vd.InterfaceC19328a1
    /* JADX INFO: renamed from: T1 */
    public final void mo93453T1(zzfp zzfpVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzfpVar);
        m48402z0(1, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19328a1
    /* JADX INFO: renamed from: Y0 */
    public final void mo93454Y0(zzfp zzfpVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzfpVar);
        m48402z0(2, parcelM48399P);
    }
}
