package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfr;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.ed0;
import com.google.android.gms.internal.ads.mg0;
import com.google.android.gms.internal.ads.zzbst;
import java.util.ArrayList;
import java.util.List;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.u1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19450u1 extends C8908dw implements InterfaceC19462w1 {
    public C19450u1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: N0 */
    public final List mo57212N0() throws RemoteException {
        Parcel parcelM48400X = m48400X(13, m48399P());
        ArrayList arrayListCreateTypedArrayList = parcelM48400X.createTypedArrayList(zzbst.CREATOR);
        parcelM48400X.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: O2 */
    public final void mo57214O2(zzfr zzfrVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzfrVar);
        m48402z0(14, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: Q */
    public final void mo57215Q(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(18, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: X5 */
    public final void mo57217X5(ed0 ed0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, ed0Var);
        m48402z0(12, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: b5 */
    public final void mo57220b5(String str, InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(null);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(6, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: g2 */
    public final void mo57223g2(mg0 mg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, mg0Var);
        m48402z0(11, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: i */
    public final void mo57225i() throws RemoteException {
        m48402z0(1, m48399P());
    }

    @Override // p680vd.InterfaceC19462w1
    /* JADX INFO: renamed from: w */
    public final void mo57229w() throws RemoteException {
        m48402z0(19, m48399P());
    }
}
