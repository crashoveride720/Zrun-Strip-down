package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: android.support.v4.media.session.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0470b extends IInterface {

    /* JADX INFO: renamed from: android.support.v4.media.session.b$a */
    public static abstract class a extends Binder implements InterfaceC0470b {

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        public static class C21408a implements InterfaceC0470b {

            /* JADX INFO: renamed from: b */
            public static InterfaceC0470b f1664b;

            /* JADX INFO: renamed from: a */
            public IBinder f1665a;

            public C21408a(IBinder iBinder) {
                this.f1665a = iBinder;
            }

            @Override // android.support.v4.media.session.InterfaceC0470b
            /* JADX INFO: renamed from: N3 */
            public void mo1732N3(InterfaceC0469a interfaceC0469a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(interfaceC0469a != null ? interfaceC0469a.asBinder() : null);
                    if (this.f1665a.transact(3, parcelObtain, parcelObtain2, 0) || a.m1734X() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.m1734X().mo1732N3(interfaceC0469a);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1665a;
            }
        }

        /* JADX INFO: renamed from: P */
        public static InterfaceC0470b m1733P(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0470b)) ? new C21408a(iBinder) : (InterfaceC0470b) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: X */
        public static InterfaceC0470b m1734X() {
            return C21408a.f1664b;
        }
    }

    /* JADX INFO: renamed from: N3 */
    void mo1732N3(InterfaceC0469a interfaceC0469a) throws RemoteException;
}
