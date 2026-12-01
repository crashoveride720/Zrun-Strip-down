package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.mg0;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.s2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19439s2 extends C8908dw implements IInterface {
    public C19439s2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
    }

    /* JADX INFO: renamed from: R1 */
    public final InterfaceC19433r2 m93583R1(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) throws RemoteException {
        InterfaceC19433r2 c19421p2;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            c19421p2 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            c19421p2 = iInterfaceQueryLocalInterface instanceof InterfaceC19433r2 ? (InterfaceC19433r2) iInterfaceQueryLocalInterface : new C19421p2(strongBinder);
        }
        parcelM48400X.recycle();
        return c19421p2;
    }
}
