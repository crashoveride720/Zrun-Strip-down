package p782ze;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: ze.a */
/* JADX INFO: loaded from: classes4.dex */
public class C21224a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f102955a;

    /* JADX INFO: renamed from: b */
    public final String f102956b;

    public C21224a(IBinder iBinder, String str) {
        this.f102955a = iBinder;
        this.f102956b = str;
    }

    /* JADX INFO: renamed from: P */
    public final Parcel m99031P(int i10, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f102955a.transact(i10, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: X */
    public final Parcel m99032X() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f102956b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f102955a;
    }
}
