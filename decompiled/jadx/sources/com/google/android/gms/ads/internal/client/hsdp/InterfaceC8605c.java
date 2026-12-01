package com.google.android.gms.ads.internal.client.hsdp;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;

/* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.c */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8605c extends IInterface {

    /* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.c$a */
    public static abstract class a extends BinderC8945ew implements InterfaceC8605c {

        /* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.c$a$a, reason: collision with other inner class name */
        public static class C21560a extends C8908dw implements InterfaceC8605c {
            public C21560a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback");
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c
            /* JADX INFO: renamed from: E */
            public void mo45565E(Bundle bundle) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49465c(parcelM48399P, bundle);
                m48402z0(3, parcelM48399P);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c
            /* JADX INFO: renamed from: j0 */
            public void mo45566j0(Bundle bundle) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49465c(parcelM48399P, bundle);
                m48402z0(2, parcelM48399P);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c
            /* JADX INFO: renamed from: t0 */
            public void mo45567t0(Bundle bundle) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49465c(parcelM48399P, bundle);
                m48402z0(1, parcelM48399P);
            }
        }

        public a() {
            super("com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback");
        }

        /* JADX INFO: renamed from: a6 */
        public static InterfaceC8605c m45568a6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback");
            return iInterfaceQueryLocalInterface instanceof InterfaceC8605c ? (InterfaceC8605c) iInterfaceQueryLocalInterface : new C21560a(iBinder);
        }

        @Override // com.google.android.gms.internal.ads.BinderC8945ew
        /* JADX INFO: renamed from: Z5 */
        public boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo45567t0(bundle);
            } else if (i10 == 2) {
                Bundle bundle2 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo45566j0(bundle2);
            } else {
                if (i10 != 3) {
                    return false;
                }
                Bundle bundle3 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo45565E(bundle3);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    /* JADX INFO: renamed from: E */
    void mo45565E(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: j0 */
    void mo45566j0(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: t0 */
    void mo45567t0(Bundle bundle) throws RemoteException;
}
