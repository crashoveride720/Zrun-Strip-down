package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p782ze.C21224a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.d1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8674d1 extends C21224a implements InterfaceC8680f1 {
    public C8674d1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8680f1
    /* JADX INFO: renamed from: i */
    public final int mo45764i() throws RemoteException {
        Parcel parcelM99031P = m99031P(2, m99032X());
        int i10 = parcelM99031P.readInt();
        parcelM99031P.recycle();
        return i10;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8680f1
    /* JADX INFO: renamed from: j */
    public final InterfaceC19071a mo45765j() throws RemoteException {
        Parcel parcelM99031P = m99031P(1, m99032X());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM99031P.readStrongBinder());
        parcelM99031P.recycle();
        return interfaceC19071aM92461X;
    }
}
