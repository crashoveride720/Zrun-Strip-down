package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import p658ue.AbstractC19073c;
import p658ue.BinderC19072b;

/* JADX INFO: loaded from: classes4.dex */
public final class ak0 extends AbstractC19073c {
    public ak0() {
        super("com.google.android.gms.ads.AdOverlayCreatorImpl");
    }

    @Override // p658ue.AbstractC19073c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo46295a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
        return iInterfaceQueryLocalInterface instanceof gk0 ? (gk0) iInterfaceQueryLocalInterface : new ek0(iBinder);
    }

    /* JADX INFO: renamed from: c */
    public final dk0 m46296c(Activity activity) {
        try {
            IBinder iBinderMo48752G = ((gk0) m92464b(activity)).mo48752G(BinderC19072b.m92462n1(activity));
            if (iBinderMo48752G == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderMo48752G.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            return iInterfaceQueryLocalInterface instanceof dk0 ? (dk0) iInterfaceQueryLocalInterface : new bk0(iBinderMo48752G);
        } catch (RemoteException e10) {
            C0195o.m908g("Could not create remote AdOverlay.", e10);
            return null;
        } catch (AbstractC19073c.a e11) {
            C0195o.m908g("Could not create remote AdOverlay.", e11);
            return null;
        }
    }
}
