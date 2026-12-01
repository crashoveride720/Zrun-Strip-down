package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.e90;
import com.google.android.gms.internal.ads.u80;
import com.google.android.gms.internal.ads.x80;
import com.google.android.gms.internal.ads.zzbmv;

/* JADX INFO: renamed from: vd.o0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19413o0 extends C8908dw implements InterfaceC19425q0 {
    public C19413o0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: D5 */
    public final void mo57000D5(InterfaceC19371h0 interfaceC19371h0) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19371h0);
        m48402z0(2, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: Q1 */
    public final void mo57001Q1(e90 e90Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, e90Var);
        m48402z0(10, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: Y4 */
    public final void mo57004Y4(zzbmv zzbmvVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzbmvVar);
        m48402z0(6, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: d2 */
    public final void mo57006d2(String str, x80 x80Var, u80 u80Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, x80Var);
        C8983fw.m49467e(parcelM48399P, u80Var);
        m48402z0(5, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: i */
    public final InterfaceC19407n0 mo57009i() throws RemoteException {
        InterfaceC19407n0 c19395l0;
        Parcel parcelM48400X = m48400X(1, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19395l0 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            c19395l0 = iInterfaceQueryLocalInterface instanceof InterfaceC19407n0 ? (InterfaceC19407n0) iInterfaceQueryLocalInterface : new C19395l0(strongBinder);
        }
        parcelM48400X.recycle();
        return c19395l0;
    }
}
