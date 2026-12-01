package p037c;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: c.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2066b extends IInterface {

    /* JADX INFO: renamed from: j1 */
    public static final String f9487j1 = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: renamed from: c.b$a */
    public static abstract class a extends Binder implements InterfaceC2066b {

        /* JADX INFO: renamed from: c.b$a$a, reason: collision with other inner class name */
        public static class C21451a implements InterfaceC2066b {

            /* JADX INFO: renamed from: a */
            public IBinder f9488a;

            public C21451a(IBinder iBinder) {
                this.f9488a = iBinder;
            }

            @Override // p037c.InterfaceC2066b
            /* JADX INFO: renamed from: C0 */
            public boolean mo8822C0(InterfaceC2065a interfaceC2065a, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2066b.f9487j1);
                    parcelObtain.writeStrongInterface(interfaceC2065a);
                    b.m8830b(parcelObtain, bundle, 0);
                    this.f9488a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p037c.InterfaceC2066b
            /* JADX INFO: renamed from: E1 */
            public boolean mo8823E1(InterfaceC2065a interfaceC2065a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2066b.f9487j1);
                    parcelObtain.writeStrongInterface(interfaceC2065a);
                    this.f9488a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p037c.InterfaceC2066b
            /* JADX INFO: renamed from: E4 */
            public boolean mo8824E4(long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2066b.f9487j1);
                    parcelObtain.writeLong(j10);
                    this.f9488a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p037c.InterfaceC2066b
            /* JADX INFO: renamed from: H4 */
            public boolean mo8825H4(InterfaceC2065a interfaceC2065a, Uri uri) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2066b.f9487j1);
                    parcelObtain.writeStrongInterface(interfaceC2065a);
                    b.m8830b(parcelObtain, uri, 0);
                    this.f9488a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p037c.InterfaceC2066b
            /* JADX INFO: renamed from: P5 */
            public boolean mo8826P5(InterfaceC2065a interfaceC2065a, Uri uri, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2066b.f9487j1);
                    parcelObtain.writeStrongInterface(interfaceC2065a);
                    b.m8830b(parcelObtain, uri, 0);
                    b.m8830b(parcelObtain, bundle, 0);
                    this.f9488a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9488a;
            }

            @Override // p037c.InterfaceC2066b
            /* JADX INFO: renamed from: k3 */
            public int mo8827k3(InterfaceC2065a interfaceC2065a, String str, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2066b.f9487j1);
                    parcelObtain.writeStrongInterface(interfaceC2065a);
                    parcelObtain.writeString(str);
                    b.m8830b(parcelObtain, bundle, 0);
                    this.f9488a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: P */
        public static InterfaceC2066b m8828P(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC2066b.f9487j1);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2066b)) ? new C21451a(iBinder) : (InterfaceC2066b) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: c.b$b */
    public static class b {
        /* JADX INFO: renamed from: b */
        public static <T extends Parcelable> void m8830b(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    boolean mo8822C0(InterfaceC2065a interfaceC2065a, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: E1 */
    boolean mo8823E1(InterfaceC2065a interfaceC2065a) throws RemoteException;

    /* JADX INFO: renamed from: E4 */
    boolean mo8824E4(long j10) throws RemoteException;

    /* JADX INFO: renamed from: H4 */
    boolean mo8825H4(InterfaceC2065a interfaceC2065a, Uri uri) throws RemoteException;

    /* JADX INFO: renamed from: P5 */
    boolean mo8826P5(InterfaceC2065a interfaceC2065a, Uri uri, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: k3 */
    int mo8827k3(InterfaceC2065a interfaceC2065a, String str, Bundle bundle) throws RemoteException;
}
