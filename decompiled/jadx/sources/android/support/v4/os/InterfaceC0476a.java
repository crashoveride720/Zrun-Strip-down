package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: android.support.v4.os.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0476a extends IInterface {

    /* JADX INFO: renamed from: c1 */
    public static final String f1679c1 = "android$support$v4$os$IResultReceiver".replace('$', '.');

    /* JADX INFO: renamed from: android.support.v4.os.a$a */
    public static abstract class a extends Binder implements InterfaceC0476a {

        /* JADX INFO: renamed from: android.support.v4.os.a$a$a, reason: collision with other inner class name */
        public static class C21409a implements InterfaceC0476a {

            /* JADX INFO: renamed from: a */
            public IBinder f1680a;

            public C21409a(IBinder iBinder) {
                this.f1680a = iBinder;
            }

            @Override // android.support.v4.os.InterfaceC0476a
            /* JADX INFO: renamed from: E3 */
            public void mo1746E3(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC0476a.f1679c1);
                    parcelObtain.writeInt(i10);
                    b.m1751d(parcelObtain, bundle, 0);
                    this.f1680a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1680a;
            }
        }

        public a() {
            attachInterface(this, InterfaceC0476a.f1679c1);
        }

        /* JADX INFO: renamed from: P */
        public static InterfaceC0476a m1747P(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC0476a.f1679c1);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0476a)) ? new C21409a(iBinder) : (InterfaceC0476a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = InterfaceC0476a.f1679c1;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            mo1746E3(parcel.readInt(), (Bundle) b.m1750c(parcel, Bundle.CREATOR));
            return true;
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.a$b */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m1750c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m1751d(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: E3 */
    void mo1746E3(int i10, Bundle bundle) throws RemoteException;
}
