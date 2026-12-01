package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ye.C20658a;
import ye.C20660c;

/* JADX INFO: renamed from: com.google.android.gms.signin.internal.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C10262f extends C20658a implements IInterface {
    public C10262f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    /* JADX INFO: renamed from: n1 */
    public final void m59508n1(zai zaiVar, InterfaceC10261e interfaceC10261e) throws RemoteException {
        Parcel parcelM97257P = m97257P();
        C20660c.m97261b(parcelM97257P, zaiVar);
        C20660c.m97262c(parcelM97257P, interfaceC10261e);
        m97258X(12, parcelM97257P);
    }
}
