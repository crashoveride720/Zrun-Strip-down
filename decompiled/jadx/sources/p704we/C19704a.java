package p704we;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: we.a */
/* JADX INFO: loaded from: classes4.dex */
public class C19704a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f98409a;

    /* JADX INFO: renamed from: b */
    public final String f98410b = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    public C19704a(IBinder iBinder, String str) {
        this.f98409a = iBinder;
    }

    /* JADX INFO: renamed from: P */
    public final Parcel m94213P() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f98410b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: X */
    public final Parcel m94214X(int i10, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f98409a.transact(i10, parcel, parcelObtain, 0);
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

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f98409a;
    }
}
