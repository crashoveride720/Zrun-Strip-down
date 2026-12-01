package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.z2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19481z2 extends C8908dw implements InterfaceC19337b3 {
    public C19481z2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // p680vd.InterfaceC19337b3
    /* JADX INFO: renamed from: G0 */
    public final void mo93467G0() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // p680vd.InterfaceC19337b3
    /* JADX INFO: renamed from: G2 */
    public final void mo93468G2(boolean z10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        ClassLoader classLoader = C8983fw.f47756a;
        parcelM48399P.writeInt(z10 ? 1 : 0);
        m48402z0(5, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19337b3
    /* JADX INFO: renamed from: H0 */
    public final void mo93469H0() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // p680vd.InterfaceC19337b3
    /* JADX INFO: renamed from: e */
    public final void mo93470e() throws RemoteException {
        m48402z0(3, m48399P());
    }

    @Override // p680vd.InterfaceC19337b3
    /* JADX INFO: renamed from: i */
    public final void mo93471i() throws RemoteException {
        m48402z0(1, m48399P());
    }
}
