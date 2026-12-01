package p680vd;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: vd.g0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC19365g0 extends BinderC8945ew implements InterfaceC19371h0 {
    public AbstractBinderC19365g0() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                mo48523k();
                break;
            case 2:
                int i12 = parcel.readInt();
                C8983fw.m49470h(parcel);
                mo48519b(i12);
                break;
            case 3:
                break;
            case 4:
                mo48521i();
                break;
            case 5:
                mo48515G0();
                break;
            case 6:
                mo48520e();
                break;
            case 7:
                mo48517L0();
                break;
            case 8:
                zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
                C8983fw.m49470h(parcel);
                mo48518Z(zzeVar);
                break;
            case 9:
                mo48516H0();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
