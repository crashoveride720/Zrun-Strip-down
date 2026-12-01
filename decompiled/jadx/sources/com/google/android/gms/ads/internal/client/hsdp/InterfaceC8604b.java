package com.google.android.gms.ads.internal.client.hsdp;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.b */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8604b extends IInterface {

    /* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.b$a */
    public static abstract class a extends BinderC8945ew implements InterfaceC8604b {

        /* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.b$a$a, reason: collision with other inner class name */
        public static class C21559a extends C8908dw implements InterfaceC8604b {
            public C21559a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback");
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8604b
            /* JADX INFO: renamed from: E */
            public void mo45562E(Bundle bundle) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49465c(parcelM48399P, bundle);
                m48401n1(2, parcelM48399P);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8604b
            /* JADX INFO: renamed from: F2 */
            public void mo45563F2(Bundle bundle) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49465c(parcelM48399P, bundle);
                m48401n1(1, parcelM48399P);
            }
        }

        public a() {
            super("com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback");
        }

        /* JADX INFO: renamed from: a6 */
        public static InterfaceC8604b m45564a6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback");
            return iInterfaceQueryLocalInterface instanceof InterfaceC8604b ? (InterfaceC8604b) iInterfaceQueryLocalInterface : new C21559a(iBinder);
        }

        @Override // com.google.android.gms.internal.ads.BinderC8945ew
        /* JADX INFO: renamed from: Z5 */
        public boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo45563F2(bundle);
            } else {
                if (i10 != 2) {
                    return false;
                }
                Bundle bundle2 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo45562E(bundle2);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: E */
    void mo45562E(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: F2 */
    void mo45563F2(Bundle bundle) throws RemoteException;
}
