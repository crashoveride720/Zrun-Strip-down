package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p782ze.BinderC21237n;
import p782ze.C21238o;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.e1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8677e1 extends BinderC21237n implements InterfaceC8680f1 {
    public AbstractBinderC8677e1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    /* JADX INFO: renamed from: X */
    public static InterfaceC8680f1 m45768X(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8680f1 ? (InterfaceC8680f1) iInterfaceQueryLocalInterface : new C8674d1(iBinder);
    }

    @Override // p782ze.BinderC21237n
    /* JADX INFO: renamed from: P */
    public final boolean mo45769P(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            InterfaceC19071a interfaceC19071aMo45765j = mo45765j();
            parcel2.writeNoException();
            C21238o.m99052b(parcel2, interfaceC19071aMo45765j);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iMo45764i = mo45764i();
            parcel2.writeNoException();
            parcel2.writeInt(iMo45764i);
        }
        return true;
    }
}
