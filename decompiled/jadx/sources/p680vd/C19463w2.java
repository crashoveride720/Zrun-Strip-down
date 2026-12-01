package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.w2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19463w2 extends C8908dw implements InterfaceC19475y2 {
    public C19463w2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController");
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: I0 */
    public final float mo46975I0() throws RemoteException {
        throw null;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: J0 */
    public final float mo46976J0() throws RemoteException {
        throw null;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: M0 */
    public final float mo46978M0() throws RemoteException {
        throw null;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: P0 */
    public final InterfaceC19337b3 mo46981P0() throws RemoteException {
        InterfaceC19337b3 c19481z2;
        Parcel parcelM48400X = m48400X(11, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19481z2 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            c19481z2 = iInterfaceQueryLocalInterface instanceof InterfaceC19337b3 ? (InterfaceC19337b3) iInterfaceQueryLocalInterface : new C19481z2(strongBinder);
        }
        parcelM48400X.recycle();
        return c19481z2;
    }

    @Override // p680vd.InterfaceC19475y2
    /* JADX INFO: renamed from: W2 */
    public final void mo46983W2(InterfaceC19337b3 interfaceC19337b3) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19337b3);
        m48402z0(8, parcelM48399P);
    }
}
