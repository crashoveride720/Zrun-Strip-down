package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.p2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19421p2 extends C8908dw implements InterfaceC19433r2 {
    public C19421p2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester");
    }

    @Override // p680vd.InterfaceC19433r2
    /* JADX INFO: renamed from: y2 */
    public final void mo54609y2(String str, InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a2);
        m48402z0(1, parcelM48399P);
    }
}
