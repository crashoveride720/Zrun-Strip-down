package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: androidx.room.k */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1204k extends IInterface {

    /* JADX INFO: renamed from: e1 */
    public static final String f5597e1 = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    /* JADX INFO: renamed from: androidx.room.k$a */
    public static abstract class a extends Binder implements InterfaceC1204k {

        /* JADX INFO: renamed from: androidx.room.k$a$a, reason: collision with other inner class name */
        public static class C21428a implements InterfaceC1204k {

            /* JADX INFO: renamed from: a */
            public IBinder f5598a;

            public C21428a(IBinder iBinder) {
                this.f5598a = iBinder;
            }

            @Override // androidx.room.InterfaceC1204k
            /* JADX INFO: renamed from: S5 */
            public void mo6403S5(InterfaceC1202j interfaceC1202j, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1204k.f5597e1);
                    parcelObtain.writeStrongInterface(interfaceC1202j);
                    parcelObtain.writeInt(i10);
                    this.f5598a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5598a;
            }

            @Override // androidx.room.InterfaceC1204k
            /* JADX INFO: renamed from: n4 */
            public int mo6404n4(InterfaceC1202j interfaceC1202j, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1204k.f5597e1);
                    parcelObtain.writeStrongInterface(interfaceC1202j);
                    parcelObtain.writeString(str);
                    this.f5598a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC1204k
            /* JADX INFO: renamed from: t3 */
            public void mo6405t3(int i10, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC1204k.f5597e1);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStringArray(strArr);
                    this.f5598a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC1204k.f5597e1);
        }

        /* JADX INFO: renamed from: P */
        public static InterfaceC1204k m6520P(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC1204k.f5597e1);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1204k)) ? new C21428a(iBinder) : (InterfaceC1204k) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = InterfaceC1204k.f5597e1;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 1) {
                int iMo6404n4 = mo6404n4(InterfaceC1202j.a.m6519P(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo6404n4);
            } else if (i10 == 2) {
                mo6403S5(InterfaceC1202j.a.m6519P(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                mo6405t3(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: S5 */
    void mo6403S5(InterfaceC1202j interfaceC1202j, int i10) throws RemoteException;

    /* JADX INFO: renamed from: n4 */
    int mo6404n4(InterfaceC1202j interfaceC1202j, String str) throws RemoteException;

    /* JADX INFO: renamed from: t3 */
    void mo6405t3(int i10, String[] strArr) throws RemoteException;
}
