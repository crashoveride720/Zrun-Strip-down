package p730xe;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: xe.a */
/* JADX INFO: loaded from: classes4.dex */
public class C20136a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f99752a;

    /* JADX INFO: renamed from: b */
    public final String f99753b = "com.google.android.gms.appset.internal.IAppSetService";

    public C20136a(IBinder iBinder, String str) {
        this.f99752a = iBinder;
    }

    /* JADX INFO: renamed from: P */
    public final Parcel m95337P() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f99753b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: X */
    public final void m95338X(int i10, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f99752a.transact(1, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f99752a;
    }
}
