package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import p782ze.BinderC21237n;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.g */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8681g extends IInterface {

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.g$a */
    public static abstract class a extends BinderC21237n implements InterfaceC8681g {
        /* JADX INFO: renamed from: X */
        public static InterfaceC8681g m45778X(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC8681g ? (InterfaceC8681g) iInterfaceQueryLocalInterface : new C8671c1(iBinder);
        }
    }

    /* JADX INFO: renamed from: p */
    Account mo45749p() throws RemoteException;
}
