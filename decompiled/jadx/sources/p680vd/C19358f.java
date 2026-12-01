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

/* JADX INFO: renamed from: vd.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C19358f extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97791b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mg0 f97792c;

    public C19358f(C19454v c19454v, Context context, mg0 mg0Var) {
        this.f97791b = context;
        this.f97792c = mg0Var;
        Objects.requireNonNull(c19454v);
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97791b, "out_of_context_tester");
        return null;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        Context context = this.f97791b;
        InterfaceC19071a interfaceC19071aM92462n1 = BinderC19072b.m92462n1(context);
        b40.m46816a(context);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43840cb)).booleanValue()) {
            try {
                return ((C19439s2) C0199s.m915a(context, "com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl", new InterfaceC0197q() { // from class: vd.e
                    @Override // ae.InterfaceC0197q
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ Object mo914a(Object obj) {
                        IBinder iBinder = (IBinder) obj;
                        if (iBinder == null) {
                            return null;
                        }
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
                        return iInterfaceQueryLocalInterface instanceof C19439s2 ? (C19439s2) iInterfaceQueryLocalInterface : new C19439s2(iBinder);
                    }
                })).m93583R1(interfaceC19071aM92462n1, this.f97792c, ModuleDescriptor.MODULE_VERSION);
            } catch (C0198r | RemoteException | NullPointerException e10) {
                al0.m46323c(this.f97791b).mo46331b(e10, "ClientApiBroker.getOutOfContextTester");
            }
        }
        return null;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        Context context = this.f97791b;
        InterfaceC19071a interfaceC19071aM92462n1 = BinderC19072b.m92462n1(context);
        b40.m46816a(context);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43840cb)).booleanValue()) {
            return interfaceC19402m1.mo45558r3(interfaceC19071aM92462n1, this.f97792c, ModuleDescriptor.MODULE_VERSION);
        }
        return null;
    }
}
