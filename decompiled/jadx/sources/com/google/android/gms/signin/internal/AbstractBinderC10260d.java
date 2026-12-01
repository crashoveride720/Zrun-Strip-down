package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import ye.BinderC20659b;
import ye.C20660c;

/* JADX INFO: renamed from: com.google.android.gms.signin.internal.d */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC10260d extends BinderC20659b implements InterfaceC10261e {
    public AbstractBinderC10260d() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // ye.BinderC20659b
    /* JADX INFO: renamed from: n1 */
    public final boolean mo59506n1(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 3:
                break;
            case 4:
                break;
            case 5:
            default:
                return false;
            case 6:
                break;
            case 7:
                break;
            case 8:
                mo59507r1((zak) C20660c.m97260a(parcel, zak.CREATOR));
                break;
            case 9:
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
