package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p782ze.C21224a;
import p782ze.C21238o;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.c1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8671c1 extends C21224a implements InterfaceC8681g {
    public C8671c1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8681g
    /* JADX INFO: renamed from: p */
    public final Account mo45749p() throws RemoteException {
        Parcel parcelM99031P = m99031P(2, m99032X());
        Account account = (Account) C21238o.m99051a(parcelM99031P, Account.CREATOR);
        parcelM99031P.recycle();
        return account;
    }
}
