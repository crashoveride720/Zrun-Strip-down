package bf;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: bf.a */
/* JADX INFO: loaded from: classes4.dex */
public class C1589a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f7261a;

    /* JADX INFO: renamed from: b */
    public final String f7262b;

    public C1589a(IBinder iBinder, String str) {
        this.f7261a = iBinder;
        this.f7262b = str;
    }

    /* JADX INFO: renamed from: P */
    public final Parcel m8278P() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f7262b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: X */
    public final void m8279X(int i10, Parcel parcel) throws RemoteException {
        try {
            this.f7261a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7261a;
    }
}
