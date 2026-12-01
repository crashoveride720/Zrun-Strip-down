package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzt;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.m2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19403m2 extends C8908dw implements InterfaceC19415o2 {
    public C19403m2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    @Override // p680vd.InterfaceC19415o2
    /* JADX INFO: renamed from: G0 */
    public final boolean mo93556G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // p680vd.InterfaceC19415o2
    /* JADX INFO: renamed from: p5 */
    public final void mo93557p5(zzt zztVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zztVar);
        m48402z0(1, parcelM48399P);
    }
}
