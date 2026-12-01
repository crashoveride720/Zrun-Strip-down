package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q80 extends BinderC8945ew implements r80 {
    /* JADX INFO: renamed from: a6 */
    public static r80 m54622a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
        return iInterfaceQueryLocalInterface instanceof r80 ? (r80) iInterfaceQueryLocalInterface : new p80(iBinder);
    }
}
