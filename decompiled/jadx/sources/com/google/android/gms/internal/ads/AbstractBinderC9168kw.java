package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kw */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC9168kw extends BinderC8945ew implements InterfaceC9206lw {
    /* JADX INFO: renamed from: a6 */
    public static InterfaceC9206lw m52054a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9206lw ? (InterfaceC9206lw) iInterfaceQueryLocalInterface : new C9131jw(iBinder);
    }
}
