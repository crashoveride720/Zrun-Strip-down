package p781zd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: zd.n0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21186n0 extends C8908dw implements InterfaceC21192p0 {
    public C21186n0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // p781zd.InterfaceC21192p0
    public final boolean zze(InterfaceC19071a interfaceC19071a, String str, String str2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // p781zd.InterfaceC21192p0
    public final void zzf(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(2, parcelM48399P);
    }

    @Override // p781zd.InterfaceC21192p0
    public final boolean zzg(InterfaceC19071a interfaceC19071a, zza zzaVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzaVar);
        Parcel parcelM48400X = m48400X(3, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }
}
