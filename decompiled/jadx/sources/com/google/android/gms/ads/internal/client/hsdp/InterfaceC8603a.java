package com.google.android.gms.ads.internal.client.hsdp;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC8945ew;
import com.google.android.gms.internal.ads.C8908dw;
import com.google.android.gms.internal.ads.C8983fw;
import java.util.ArrayList;
import java.util.List;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8603a extends IInterface {

    /* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.a$a */
    public static abstract class a extends BinderC8945ew implements InterfaceC8603a {

        /* JADX INFO: renamed from: com.google.android.gms.ads.internal.client.hsdp.a$a$a, reason: collision with other inner class name */
        public static class C21558a extends C8908dw implements InterfaceC8603a {
            public C21558a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8603a
            public void endSession(InterfaceC19071a interfaceC19071a, String str) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49467e(parcelM48399P, interfaceC19071a);
                parcelM48399P.writeString(str);
                m48402z0(2, parcelM48399P);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8603a
            public void open(InterfaceC19071a interfaceC19071a, String str, String str2, Bundle bundle, boolean z10, InterfaceC8605c interfaceC8605c) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49467e(parcelM48399P, interfaceC19071a);
                parcelM48399P.writeString(str);
                parcelM48399P.writeString(str2);
                C8983fw.m49465c(parcelM48399P, bundle);
                parcelM48399P.writeInt(z10 ? 1 : 0);
                C8983fw.m49467e(parcelM48399P, interfaceC8605c);
                m48402z0(3, parcelM48399P);
            }

            @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8603a
            public void prewarm(InterfaceC19071a interfaceC19071a, List<Bundle> list, InterfaceC8604b interfaceC8604b) throws RemoteException {
                Parcel parcelM48399P = m48399P();
                C8983fw.m49467e(parcelM48399P, interfaceC19071a);
                parcelM48399P.writeTypedList(list);
                C8983fw.m49467e(parcelM48399P, interfaceC8604b);
                m48402z0(1, parcelM48399P);
            }
        }

        public a() {
            super("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
        }

        public static InterfaceC8603a asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
            return iInterfaceQueryLocalInterface instanceof InterfaceC8603a ? (InterfaceC8603a) iInterfaceQueryLocalInterface : new C21558a(iBinder);
        }

        @Override // com.google.android.gms.internal.ads.BinderC8945ew
        /* JADX INFO: renamed from: Z5 */
        public boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                InterfaceC8604b interfaceC8604bM45564a6 = InterfaceC8604b.a.m45564a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                prewarm(interfaceC19071aM92461X, arrayListCreateTypedArrayList, interfaceC8604bM45564a6);
            } else if (i10 == 2) {
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                String string = parcel.readString();
                C8983fw.m49470h(parcel);
                endSession(interfaceC19071aM92461X2, string);
            } else {
                if (i10 != 3) {
                    return false;
                }
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                boolean zM49463a = C8983fw.m49463a(parcel);
                InterfaceC8605c interfaceC8605cM45568a6 = InterfaceC8605c.a.m45568a6(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                open(interfaceC19071aM92461X3, string2, string3, bundle, zM49463a, interfaceC8605cM45568a6);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void endSession(InterfaceC19071a interfaceC19071a, String str) throws RemoteException;

    void open(InterfaceC19071a interfaceC19071a, String str, String str2, Bundle bundle, boolean z10, InterfaceC8605c interfaceC8605c) throws RemoteException;

    void prewarm(InterfaceC19071a interfaceC19071a, List<Bundle> list, InterfaceC8604b interfaceC8604b) throws RemoteException;
}
