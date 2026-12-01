package p680vd;

import ae.C0195o;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.mg0;
import p658ue.AbstractC19073c;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.p4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19423p4 extends AbstractC19073c {
    public C19423p4() {
        super("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl");
    }

    @Override // p658ue.AbstractC19073c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo46295a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
        return iInterfaceQueryLocalInterface instanceof C19431r0 ? (C19431r0) iInterfaceQueryLocalInterface : new C19431r0(iBinder);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC19425q0 m93579c(Context context, String str, mg0 mg0Var) {
        try {
            IBinder iBinderM93580R1 = ((C19431r0) m92464b(context)).m93580R1(BinderC19072b.m92462n1(context), str, mg0Var, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM93580R1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM93580R1.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            return iInterfaceQueryLocalInterface instanceof InterfaceC19425q0 ? (InterfaceC19425q0) iInterfaceQueryLocalInterface : new C19413o0(iBinderM93580R1);
        } catch (RemoteException e10) {
            e = e10;
            C0195o.m908g("Could not create remote builder for AdLoader.", e);
            return null;
        } catch (AbstractC19073c.a e11) {
            e = e11;
            C0195o.m908g("Could not create remote builder for AdLoader.", e);
            return null;
        }
    }
}
