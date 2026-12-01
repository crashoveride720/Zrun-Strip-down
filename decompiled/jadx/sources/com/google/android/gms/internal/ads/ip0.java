package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ip0 extends BinderC8945ew implements jp0 {
    /* JADX INFO: renamed from: a6 */
    public static jp0 m50801a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
        return iInterfaceQueryLocalInterface instanceof jp0 ? (jp0) iInterfaceQueryLocalInterface : new hp0(iBinder);
    }
}
