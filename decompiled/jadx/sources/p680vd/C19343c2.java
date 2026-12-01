package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C8908dw;

/* JADX INFO: renamed from: vd.c2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19343c2 extends C8908dw implements InterfaceC19355e2 {
    public C19343c2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMuteThisAdReason");
    }

    @Override // p680vd.InterfaceC19355e2
    /* JADX INFO: renamed from: G0 */
    public final String mo93477G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // p680vd.InterfaceC19355e2
    /* JADX INFO: renamed from: i */
    public final String mo93478i() throws RemoteException {
        Parcel parcelM48400X = m48400X(1, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }
}
