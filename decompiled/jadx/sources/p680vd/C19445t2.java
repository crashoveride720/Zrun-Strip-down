package p680vd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: vd.t2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19445t2 extends C8908dw implements InterfaceC19457v2 {
    public C19445t2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: G0 */
    public final String mo51273G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: H0 */
    public final zzv mo51274H0() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        zzv zzvVar = (zzv) C8983fw.m49464b(parcelM48400X, zzv.CREATOR);
        parcelM48400X.recycle();
        return zzvVar;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: I0 */
    public final String mo51275I0() throws RemoteException {
        Parcel parcelM48400X = m48400X(6, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: L0 */
    public final Bundle mo51277L0() throws RemoteException {
        Parcel parcelM48400X = m48400X(5, m48399P());
        Bundle bundle = (Bundle) C8983fw.m49464b(parcelM48400X, Bundle.CREATOR);
        parcelM48400X.recycle();
        return bundle;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: e */
    public final List mo51280e() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        ArrayList arrayListCreateTypedArrayList = parcelM48400X.createTypedArrayList(zzv.CREATOR);
        parcelM48400X.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p680vd.InterfaceC19457v2
    /* JADX INFO: renamed from: i */
    public final String mo51281i() throws RemoteException {
        Parcel parcelM48400X = m48400X(1, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }
}
