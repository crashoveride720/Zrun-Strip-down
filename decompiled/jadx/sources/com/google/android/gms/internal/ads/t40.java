package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t40 extends BinderC8945ew implements u40 {
    public t40() {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String strMo55439k = mo55439k();
            parcel2.writeNoException();
            parcel2.writeString(strMo55439k);
        } else if (i10 == 2) {
            String strMo55440p = mo55440p();
            parcel2.writeNoException();
            parcel2.writeString(strMo55440p);
        } else if (i10 == 3) {
            InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
            C8983fw.m49470h(parcel);
            mo55436O(interfaceC19071aM92461X);
            parcel2.writeNoException();
        } else if (i10 == 4) {
            mo55438j();
            parcel2.writeNoException();
        } else {
            if (i10 != 5) {
                return false;
            }
            mo55437i();
            parcel2.writeNoException();
        }
        return true;
    }
}
