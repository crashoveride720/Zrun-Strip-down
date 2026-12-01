package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.InterfaceC9320oy;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.s0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19437s0 extends C8908dw implements InterfaceC19449u0 {
    public C19437s0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: C4 */
    public final void mo47506C4(zzm zzmVar, InterfaceC19389k0 interfaceC19389k0) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19389k0);
        m48402z0(43, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: E2 */
    public final boolean mo47507E2(zzm zzmVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzmVar);
        Parcel parcelM48400X = m48400X(4, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: G0 */
    public final void mo47508G0() throws RemoteException {
        m48402z0(6, m48399P());
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I3 */
    public final void mo47510I3(boolean z10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        ClassLoader classLoader = C8983fw.f47756a;
        parcelM48399P.writeInt(z10 ? 1 : 0);
        m48402z0(34, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M0 */
    public final zzr mo47515M0() throws RemoteException {
        Parcel parcelM48400X = m48400X(12, m48399P());
        zzr zzrVar = (zzr) C8983fw.m49464b(parcelM48400X, zzr.CREATOR);
        parcelM48400X.recycle();
        return zzrVar;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Q0 */
    public final String mo47518Q0() throws RemoteException {
        Parcel parcelM48400X = m48400X(31, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: R2 */
    public final void mo47519R2(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(44, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: X0 */
    public final void mo47521X0(long j10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeLong(j10);
        m48402z0(48, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Z3 */
    public final void mo47522Z3(InterfaceC19426q1 interfaceC19426q1) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19426q1);
        m48402z0(45, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a0 */
    public final long mo47523a0() throws RemoteException {
        Parcel parcelM48400X = m48400X(47, m48399P());
        long j10 = parcelM48400X.readLong();
        parcelM48400X.recycle();
        return j10;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: f */
    public final InterfaceC19457v2 mo47530f() throws RemoteException {
        InterfaceC19457v2 c19445t2;
        Parcel parcelM48400X = m48400X(41, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19445t2 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            c19445t2 = iInterfaceQueryLocalInterface instanceof InterfaceC19457v2 ? (InterfaceC19457v2) iInterfaceQueryLocalInterface : new C19445t2(strongBinder);
        }
        parcelM48400X.recycle();
        return c19445t2;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h1 */
    public final void mo47532h1(InterfaceC19353e0 interfaceC19353e0) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19353e0);
        m48402z0(20, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: i */
    public final void mo47534i() throws RemoteException {
        m48402z0(5, m48399P());
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: j4 */
    public final void mo47535j4(zzfw zzfwVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzfwVar);
        m48402z0(29, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo47536k() throws RemoteException {
        Parcel parcelM48400X = m48400X(1, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k2 */
    public final void mo47537k2(InterfaceC9320oy interfaceC9320oy) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC9320oy);
        m48402z0(40, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m0 */
    public final void mo47540m0(boolean z10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        ClassLoader classLoader = C8983fw.f47756a;
        parcelM48399P.writeInt(z10 ? 1 : 0);
        m48402z0(22, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: n5 */
    public final void mo47542n5(InterfaceC19371h0 interfaceC19371h0) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19371h0);
        m48402z0(7, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p */
    public final void mo47543p() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: s3 */
    public final void mo47547s3(zzr zzrVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzrVar);
        m48402z0(13, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: v1 */
    public final void mo47549v1(InterfaceC19415o2 interfaceC19415o2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19415o2);
        m48402z0(42, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: x2 */
    public final void mo47550x2(InterfaceC19384j1 interfaceC19384j1) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19384j1);
        m48402z0(8, parcelM48399P);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: y */
    public final InterfaceC19475y2 mo47551y() throws RemoteException {
        InterfaceC19475y2 c19463w2;
        Parcel parcelM48400X = m48400X(26, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19463w2 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            c19463w2 = iInterfaceQueryLocalInterface instanceof InterfaceC19475y2 ? (InterfaceC19475y2) iInterfaceQueryLocalInterface : new C19463w2(strongBinder);
        }
        parcelM48400X.recycle();
        return c19463w2;
    }
}
