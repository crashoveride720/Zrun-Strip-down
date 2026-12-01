package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w40 extends BinderC8945ew implements x40 {
    /* JADX INFO: renamed from: a6 */
    public static x40 m57242a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
        return iInterfaceQueryLocalInterface instanceof x40 ? (x40) iInterfaceQueryLocalInterface : new v40(iBinder);
    }
}
