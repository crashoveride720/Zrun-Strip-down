package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.g2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19367g2 extends C8908dw implements InterfaceC19379i2 {
    public C19367g2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
    }

    @Override // p680vd.InterfaceC19379i2
    /* JADX INFO: renamed from: Y1 */
    public final void mo54116Y1(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(1, parcelM48399P);
    }
}
