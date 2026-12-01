package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class pd0 extends BinderC8945ew implements qd0 {
    /* JADX INFO: renamed from: a6 */
    public static qd0 m54221a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
        return iInterfaceQueryLocalInterface instanceof qd0 ? (qd0) iInterfaceQueryLocalInterface : new od0(iBinder);
    }
}
