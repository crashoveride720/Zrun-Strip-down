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

/* JADX INFO: renamed from: vd.s4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19441s4 extends AbstractC19073c {
    public C19441s4() {
        super("com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl");
    }

    @Override // p658ue.AbstractC19073c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo46295a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
        return iInterfaceQueryLocalInterface instanceof C19366g1 ? (C19366g1) iInterfaceQueryLocalInterface : new C19366g1(iBinder);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC19360f1 m93584c(Context context, mg0 mg0Var) {
        try {
            IBinder iBinderM93525R1 = ((C19366g1) m92464b(context)).m93525R1(BinderC19072b.m92462n1(context), mg0Var, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM93525R1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM93525R1.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
            return iInterfaceQueryLocalInterface instanceof InterfaceC19360f1 ? (InterfaceC19360f1) iInterfaceQueryLocalInterface : new C19348d1(iBinderM93525R1);
        } catch (RemoteException e10) {
            e = e10;
            C0195o.m908g("Could not get remote AdPreloaderCreator.", e);
            return null;
        } catch (NullPointerException e11) {
            e = e11;
            C0195o.m908g("Could not get remote AdPreloaderCreator.", e);
            return null;
        } catch (AbstractC19073c.a e12) {
            e = e12;
            C0195o.m908g("Could not get remote AdPreloaderCreator.", e);
            return null;
        }
    }
}
