package p704we;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: we.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C19707d extends C19704a implements InterfaceC19709f {
    public C19707d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // p704we.InterfaceC19709f
    /* JADX INFO: renamed from: j */
    public final boolean mo94217j() throws RemoteException {
        Parcel parcelM94214X = m94214X(6, m94213P());
        boolean zM94216b = C19706c.m94216b(parcelM94214X);
        parcelM94214X.recycle();
        return zM94216b;
    }

    @Override // p704we.InterfaceC19709f
    /* JADX INFO: renamed from: p1 */
    public final boolean mo94218p1(boolean z10) throws RemoteException {
        Parcel parcelM94213P = m94213P();
        C19706c.m94215a(parcelM94213P, true);
        Parcel parcelM94214X = m94214X(2, parcelM94213P);
        boolean zM94216b = C19706c.m94216b(parcelM94214X);
        parcelM94214X.recycle();
        return zM94216b;
    }

    @Override // p704we.InterfaceC19709f
    public final String zzc() throws RemoteException {
        Parcel parcelM94214X = m94214X(1, m94213P());
        String string = parcelM94214X.readString();
        parcelM94214X.recycle();
        return string;
    }
}
