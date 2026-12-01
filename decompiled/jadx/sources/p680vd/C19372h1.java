package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C8908dw;

/* JADX INFO: renamed from: vd.h1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19372h1 extends C8908dw implements InterfaceC19384j1 {
    public C19372h1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAppEventListener");
    }

    @Override // p680vd.InterfaceC19384j1
    /* JADX INFO: renamed from: f5 */
    public final void mo49476f5(String str, String str2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        m48402z0(1, parcelM48399P);
    }
}
