package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.b1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19335b1 extends C8908dw implements InterfaceC19342c1 {
    public C19335b1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
    }

    @Override // p680vd.InterfaceC19342c1
    /* JADX INFO: renamed from: E5 */
    public final void mo93463E5(String str, InterfaceC19457v2 interfaceC19457v2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, interfaceC19457v2);
        m48402z0(1, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19342c1
    /* JADX INFO: renamed from: F4 */
    public final void mo93464F4(String str, zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(3, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19342c1
    /* JADX INFO: renamed from: n */
    public final void mo93465n(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(2, parcelM48399P);
    }
}
