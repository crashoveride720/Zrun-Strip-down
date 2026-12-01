package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.mg0;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.v0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19455v0 extends C8908dw implements IInterface {
    public C19455v0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator");
    }

    /* JADX INFO: renamed from: R1 */
    public final IBinder m93614R1(InterfaceC19071a interfaceC19071a, zzr zzrVar, String str, mg0 mg0Var, int i10, int i11) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        parcelM48399P.writeInt(i11);
        Parcel parcelM48400X = m48400X(2, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        parcelM48400X.recycle();
        return strongBinder;
    }
}
