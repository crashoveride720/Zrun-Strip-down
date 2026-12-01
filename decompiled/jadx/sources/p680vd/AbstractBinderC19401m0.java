package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.m0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19401m0 extends BinderC8945ew implements InterfaceC19407n0 {
    public AbstractBinderC19401m0() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            zzm zzmVar = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
            C8983fw.m49470h(parcel);
            mo57481l4(zzmVar);
            parcel2.writeNoException();
        } else if (i10 == 2) {
            String strMo57477G0 = mo57477G0();
            parcel2.writeNoException();
            parcel2.writeString(strMo57477G0);
        } else if (i10 == 3) {
            boolean zMo57479e = mo57479e();
            parcel2.writeNoException();
            ClassLoader classLoader = C8983fw.f47756a;
            parcel2.writeInt(zMo57479e ? 1 : 0);
        } else if (i10 == 4) {
            String strMo57478H0 = mo57478H0();
            parcel2.writeNoException();
            parcel2.writeString(strMo57478H0);
        } else {
            if (i10 != 5) {
                return false;
            }
            zzm zzmVar2 = (zzm) C8983fw.m49464b(parcel, zzm.CREATOR);
            int i12 = parcel.readInt();
            C8983fw.m49470h(parcel);
            mo57480g4(zzmVar2, i12);
            parcel2.writeNoException();
        }
        return true;
    }
}
