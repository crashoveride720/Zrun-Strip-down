package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.l0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19395l0 extends C8908dw implements InterfaceC19407n0 {
    public C19395l0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: l4 */
    public final void mo57481l4(zzm zzmVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzmVar);
        m48402z0(1, parcelM48399P);
    }
}
