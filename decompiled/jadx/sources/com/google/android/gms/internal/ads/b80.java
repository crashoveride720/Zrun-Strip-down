package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b80 extends BinderC8945ew implements c80 {
    public b80() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            mo47673n0(interfaceC19071aM92461X);
        } else if (i10 == 2) {
            mo47674p();
        } else {
            if (i10 != 3) {
                return false;
            }
            InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            mo47672O(interfaceC19071aM92461X2);
        }
        parcel2.writeNoException();
        return true;
    }
}
