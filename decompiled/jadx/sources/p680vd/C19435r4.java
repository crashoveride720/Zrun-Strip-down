package p680vd;

import ae.C0195o;
import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.cl0;
import com.google.android.gms.internal.ads.mg0;
import p658ue.AbstractC19073c;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.r4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19435r4 extends AbstractC19073c {

    /* JADX INFO: renamed from: c */
    public cl0 f97873c;

    public C19435r4() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    @Override // p658ue.AbstractC19073c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo46295a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        return iInterfaceQueryLocalInterface instanceof C19455v0 ? (C19455v0) iInterfaceQueryLocalInterface : new C19455v0(iBinder);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC19449u0 m93582c(Context context, zzr zzrVar, String str, mg0 mg0Var, int i10) {
        b40.m46816a(context);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44200wc)).booleanValue()) {
            try {
                IBinder iBinderM93614R1 = ((C19455v0) m92464b(context)).m93614R1(BinderC19072b.m92462n1(context), zzrVar, str, mg0Var, ModuleDescriptor.MODULE_VERSION, i10);
                if (iBinderM93614R1 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinderM93614R1.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                return iInterfaceQueryLocalInterface instanceof InterfaceC19449u0 ? (InterfaceC19449u0) iInterfaceQueryLocalInterface : new C19437s0(iBinderM93614R1);
            } catch (RemoteException e10) {
                e = e10;
                C0195o.m903b("Could not create remote AdManager.", e);
                return null;
            } catch (AbstractC19073c.a e11) {
                e = e11;
                C0195o.m903b("Could not create remote AdManager.", e);
                return null;
            }
        }
        try {
            IBinder iBinderM93614R2 = ((C19455v0) C0199s.m915a(context, "com.google.android.gms.ads.ChimeraAdManagerCreatorImpl", new InterfaceC0197q() { // from class: vd.q4
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                    return iInterfaceQueryLocalInterface2 instanceof C19455v0 ? (C19455v0) iInterfaceQueryLocalInterface2 : new C19455v0(iBinder);
                }
            })).m93614R1(BinderC19072b.m92462n1(context), zzrVar, str, mg0Var, ModuleDescriptor.MODULE_VERSION, i10);
            if (iBinderM93614R2 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface2 = iBinderM93614R2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            return iInterfaceQueryLocalInterface2 instanceof InterfaceC19449u0 ? (InterfaceC19449u0) iInterfaceQueryLocalInterface2 : new C19437s0(iBinderM93614R2);
        } catch (C0198r e12) {
            e = e12;
            Throwable th2 = e;
            cl0 cl0VarM46323c = al0.m46323c(context);
            this.f97873c = cl0VarM46323c;
            cl0VarM46323c.mo46331b(th2, "AdManagerCreator.newAdManagerByDynamiteLoader");
            C0195o.m910i("#007 Could not call remote method.", th2);
            return null;
        } catch (RemoteException e13) {
            e = e13;
            Throwable th3 = e;
            cl0 cl0VarM46323c2 = al0.m46323c(context);
            this.f97873c = cl0VarM46323c2;
            cl0VarM46323c2.mo46331b(th3, "AdManagerCreator.newAdManagerByDynamiteLoader");
            C0195o.m910i("#007 Could not call remote method.", th3);
            return null;
        } catch (NullPointerException e14) {
            e = e14;
            Throwable th4 = e;
            cl0 cl0VarM46323c3 = al0.m46323c(context);
            this.f97873c = cl0VarM46323c3;
            cl0VarM46323c3.mo46331b(th4, "AdManagerCreator.newAdManagerByDynamiteLoader");
            C0195o.m910i("#007 Could not call remote method.", th4);
            return null;
        }
    }
}
