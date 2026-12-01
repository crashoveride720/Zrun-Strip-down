package ye;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: ye.a */
/* JADX INFO: loaded from: classes4.dex */
public class C20658a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f101527a;

    /* JADX INFO: renamed from: b */
    public final String f101528b;

    public C20658a(IBinder iBinder, String str) {
        this.f101527a = iBinder;
        this.f101528b = str;
    }

    /* JADX INFO: renamed from: P */
    public final Parcel m97257P() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f101528b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: X */
    public final void m97258X(int i10, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f101527a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f101527a;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m97259z0(int i10, Parcel parcel) throws RemoteException {
        try {
            this.f101527a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
