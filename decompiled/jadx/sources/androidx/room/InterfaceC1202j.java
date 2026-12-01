package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: androidx.room.j */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1202j extends IInterface {

    /* JADX INFO: renamed from: d1 */
    public static final String f5595d1 = "androidx$room$IMultiInstanceInvalidationCallback".replace('$', '.');

    /* JADX INFO: renamed from: androidx.room.j$a */
    public static abstract class a extends Binder implements InterfaceC1202j {

        /* JADX INFO: renamed from: androidx.room.j$a$a, reason: collision with other inner class name */
        public static class C21427a implements InterfaceC1202j {

            /* JADX INFO: renamed from: a */
            public IBinder f5596a;

            public C21427a(IBinder iBinder) {
                this.f5596a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5596a;
            }

            @Override // androidx.room.InterfaceC1202j
            /* JADX INFO: renamed from: o1 */
            public void mo6518o1(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1202j.f5595d1);
                    parcelObtain.writeStringArray(strArr);
                    this.f5596a.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC1202j.f5595d1);
        }

        /* JADX INFO: renamed from: P */
        public static InterfaceC1202j m6519P(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC1202j.f5595d1);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1202j)) ? new C21427a(iBinder) : (InterfaceC1202j) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = InterfaceC1202j.f5595d1;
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
            mo6518o1(parcel.createStringArray());
            return true;
        }
    }

    /* JADX INFO: renamed from: o1 */
    void mo6518o1(String[] strArr) throws RemoteException;
}
