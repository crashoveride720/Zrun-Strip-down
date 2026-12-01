package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hw */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC9058hw extends BinderC8945ew implements InterfaceC9094iw {
    /* JADX INFO: renamed from: a6 */
    public static InterfaceC9094iw m50463a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9094iw ? (InterfaceC9094iw) iInterfaceQueryLocalInterface : new C9021gw(iBinder);
    }
}
