package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.mg0;

/* JADX INFO: renamed from: vd.d1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19348d1 extends C8908dw implements InterfaceC19360f1 {
    public C19348d1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: c0 */
    public final void mo53415c0(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(18, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19360f1
    /* JADX INFO: renamed from: i3 */
    public final void mo53416i3(mg0 mg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, mg0Var);
        m48402z0(8, parcelM48399P);
    }
}
