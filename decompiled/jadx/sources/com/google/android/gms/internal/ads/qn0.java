package com.google.android.gms.internal.ads;

import ae.C0195o;
import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p658ue.BinderC19072b;

/* JADX INFO: loaded from: classes4.dex */
public final class qn0 {
    /* JADX INFO: renamed from: a */
    public static final en0 m54754a(Context context, String str, mg0 mg0Var) {
        try {
            IBinder iBinderM50771R1 = ((in0) C0199s.m915a(context, "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl", new InterfaceC0197q() { // from class: com.google.android.gms.internal.ads.pn0
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
                    return iInterfaceQueryLocalInterface instanceof in0 ? (in0) iInterfaceQueryLocalInterface : new in0(iBinder);
                }
            })).m50771R1(BinderC19072b.m92462n1(context), str, mg0Var, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM50771R1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM50771R1.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            return iInterfaceQueryLocalInterface instanceof en0 ? (en0) iInterfaceQueryLocalInterface : new cn0(iBinderM50771R1);
        } catch (C0198r e10) {
            e = e10;
            C0195o.m910i("#007 Could not call remote method.", e);
            return null;
        } catch (RemoteException e11) {
            e = e11;
            C0195o.m910i("#007 Could not call remote method.", e);
            return null;
        }
    }
}
