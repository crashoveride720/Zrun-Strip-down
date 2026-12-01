package p680vd;

import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.mg0;
import java.util.Objects;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C19424q extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97863b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mg0 f97864c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19454v f97865d;

    public C19424q(C19454v c19454v, Context context, mg0 mg0Var) {
        this.f97863b = context;
        this.f97864c = mg0Var;
        Objects.requireNonNull(c19454v);
        this.f97865d = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97863b, "ads_preloader");
        return null;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        InterfaceC19360f1 c19348d1;
        Context context = this.f97863b;
        InterfaceC19071a interfaceC19071aM92462n1 = BinderC19072b.m92462n1(context);
        b40.m46816a(context);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44200wc)).booleanValue()) {
            return this.f97865d.m93613s().m93584c(this.f97863b, this.f97864c);
        }
        try {
            C19366g1 c19366g1 = (C19366g1) C0199s.m915a(context, "com.google.android.gms.ads.ChimeraAdPreloaderCreatorImpl", new InterfaceC0197q() { // from class: vd.p
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
                    return iInterfaceQueryLocalInterface instanceof C19366g1 ? (C19366g1) iInterfaceQueryLocalInterface : new C19366g1(iBinder);
                }
            });
            mg0 mg0Var = this.f97864c;
            IBinder iBinderM93525R1 = c19366g1.m93525R1(interfaceC19071aM92462n1, mg0Var, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM93525R1 == null) {
                c19348d1 = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderM93525R1.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                c19348d1 = iInterfaceQueryLocalInterface instanceof InterfaceC19360f1 ? (InterfaceC19360f1) iInterfaceQueryLocalInterface : new C19348d1(iBinderM93525R1);
            }
            c19348d1.mo53416i3(mg0Var);
            return c19348d1;
        } catch (C0198r e10) {
            e = e10;
            C19454v c19454v = this.f97865d;
            c19454v.m93612r(al0.m46323c(this.f97863b));
            c19454v.m93611q().mo46331b(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (RemoteException e11) {
            e = e11;
            C19454v c19454v2 = this.f97865d;
            c19454v2.m93612r(al0.m46323c(this.f97863b));
            c19454v2.m93611q().mo46331b(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (NullPointerException e12) {
            e = e12;
            C19454v c19454v3 = this.f97865d;
            c19454v3.m93612r(al0.m46323c(this.f97863b));
            c19454v3.m93611q().mo46331b(e, "ClientApiBroker.getAdPreloader");
            return null;
        }
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45547R5(BinderC19072b.m92462n1(this.f97863b), this.f97864c, ModuleDescriptor.MODULE_VERSION);
    }
}
