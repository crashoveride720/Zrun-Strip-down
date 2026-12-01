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

/* JADX INFO: renamed from: vd.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C19412o extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97843b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f97844c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mg0 f97845d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19454v f97846e;

    public C19412o(C19454v c19454v, Context context, String str, mg0 mg0Var) {
        this.f97843b = context;
        this.f97844c = str;
        this.f97845d = mg0Var;
        Objects.requireNonNull(c19454v);
        this.f97846e = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97843b, "native_ad");
        return new BinderC19482z3();
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        Context context = this.f97843b;
        b40.m46816a(context);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44200wc)).booleanValue()) {
            return this.f97846e.m93607m().m93579c(this.f97843b, this.f97844c, this.f97845d);
        }
        try {
            IBinder iBinderM93580R1 = ((C19431r0) C0199s.m915a(context, "com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl", new InterfaceC0197q() { // from class: vd.n
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                    return iInterfaceQueryLocalInterface instanceof C19431r0 ? (C19431r0) iInterfaceQueryLocalInterface : new C19431r0(iBinder);
                }
            })).m93580R1(BinderC19072b.m92462n1(context), this.f97844c, this.f97845d, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM93580R1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM93580R1.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            return iInterfaceQueryLocalInterface instanceof InterfaceC19425q0 ? (InterfaceC19425q0) iInterfaceQueryLocalInterface : new C19413o0(iBinderM93580R1);
        } catch (C0198r e10) {
            e = e10;
            C19454v c19454v = this.f97846e;
            c19454v.m93612r(al0.m46323c(this.f97843b));
            c19454v.m93611q().mo46331b(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        } catch (RemoteException e11) {
            e = e11;
            C19454v c19454v2 = this.f97846e;
            c19454v2.m93612r(al0.m46323c(this.f97843b));
            c19454v2.m93611q().mo46331b(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        } catch (NullPointerException e12) {
            e = e12;
            C19454v c19454v3 = this.f97846e;
            c19454v3.m93612r(al0.m46323c(this.f97843b));
            c19454v3.m93611q().mo46331b(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        }
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45557m4(BinderC19072b.m92462n1(this.f97843b), this.f97844c, this.f97845d, ModuleDescriptor.MODULE_VERSION);
    }
}
