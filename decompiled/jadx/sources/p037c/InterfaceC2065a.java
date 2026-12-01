package p037c;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: c.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2065a extends IInterface {

    /* JADX INFO: renamed from: i1 */
    public static final String f9486i1 = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* JADX INFO: renamed from: c.a$a */
    public static abstract class a extends Binder implements InterfaceC2065a {
        public a() {
            attachInterface(this, InterfaceC2065a.f9486i1);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = InterfaceC2065a.f9486i1;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    mo8817r5(parcel.readInt(), (Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                case 3:
                    mo8808H2(parcel.readString(), (Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                case 4:
                    mo8811K5((Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    mo8809I5(parcel.readString(), (Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    mo8813N5(parcel.readInt(), (Uri) b.m8820c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle bundleMo8807H1 = mo8807H1(parcel.readString(), (Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.m8821d(parcel2, bundleMo8807H1, 1);
                    return true;
                case 8:
                    mo8815V4(parcel.readInt(), parcel.readInt(), (Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                case 9:
                    mo8814P2((Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                case 10:
                    mo8816l1(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                case 11:
                    mo8810J4((Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                case 12:
                    mo8812N4((Bundle) b.m8820c(parcel, Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }
    }

    /* JADX INFO: renamed from: c.a$b */
    public static class b {
        /* JADX INFO: renamed from: c */
        public static <T> T m8820c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static <T extends Parcelable> void m8821d(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: H1 */
    Bundle mo8807H1(String str, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: H2 */
    void mo8808H2(String str, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: I5 */
    void mo8809I5(String str, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: J4 */
    void mo8810J4(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: K5 */
    void mo8811K5(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: N4 */
    void mo8812N4(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: N5 */
    void mo8813N5(int i10, Uri uri, boolean z10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: P2 */
    void mo8814P2(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: V4 */
    void mo8815V4(int i10, int i11, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: l1 */
    void mo8816l1(int i10, int i11, int i12, int i13, int i14, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: r5 */
    void mo8817r5(int i10, Bundle bundle) throws RemoteException;
}
