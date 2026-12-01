package p782ze;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: ze.n */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC21237n extends Binder implements IInterface {
    public BinderC21237n(String str) {
        attachInterface(this, str);
    }

    /* JADX INFO: renamed from: P */
    public boolean mo45769P(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i10, parcel, parcel2, i11)) {
            return true;
        }
        return mo45769P(i10, parcel, parcel2, i11);
    }
}
