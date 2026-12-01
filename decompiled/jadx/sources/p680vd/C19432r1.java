package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzez;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import com.google.android.gms.internal.ads.lg0;
import com.google.android.gms.internal.ads.mg0;

/* JADX INFO: renamed from: vd.r1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19432r1 extends C8908dw implements InterfaceC19444t1 {
    public C19432r1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // p680vd.InterfaceC19444t1
    public final mg0 getAdapterCreator() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        mg0 mg0VarM52283a6 = lg0.m52283a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return mg0VarM52283a6;
    }

    @Override // p680vd.InterfaceC19444t1
    public final zzez getLiteSdkVersion() throws RemoteException {
        Parcel parcelM48400X = m48400X(1, m48399P());
        zzez zzezVar = (zzez) C8983fw.m49464b(parcelM48400X, zzez.CREATOR);
        parcelM48400X.recycle();
        return zzezVar;
    }
}
