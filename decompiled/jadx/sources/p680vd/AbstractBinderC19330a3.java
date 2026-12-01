package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.a3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19330a3 extends BinderC8945ew implements InterfaceC19337b3 {
    public AbstractBinderC19330a3() {
        super("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            mo93471i();
        } else if (i10 == 2) {
            mo93467G0();
        } else if (i10 == 3) {
            mo93470e();
        } else if (i10 == 4) {
            mo93469H0();
        } else {
            if (i10 != 5) {
                return false;
            }
            boolean zM49463a = C8983fw.m49463a(parcel);
            C8983fw.m49470h(parcel);
            mo93468G2(zM49463a);
        }
        parcel2.writeNoException();
        return true;
    }
}
