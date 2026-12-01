package p680vd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.x1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19468x1 extends C8908dw implements IInterface {
    public C19468x1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
    }

    /* JADX INFO: renamed from: R1 */
    public final IBinder m93631R1(InterfaceC19071a interfaceC19071a, int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        parcelM48400X.recycle();
        return strongBinder;
    }
}
