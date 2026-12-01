package p680vd;

import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.mg0;
import com.google.android.gms.internal.ads.yj0;
import com.google.android.gms.internal.ads.zj0;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C19382j extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97819b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mg0 f97820c;

    public C19382j(C19454v c19454v, Context context, mg0 mg0Var) {
        this.f97819b = context;
        this.f97820c = mg0Var;
        Objects.requireNonNull(c19454v);
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        return null;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        Context context = this.f97819b;
        try {
            return ((zj0) C0199s.m915a(context, "com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl", new InterfaceC0197q() { // from class: vd.i
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    return yj0.m58260a6((IBinder) obj);
                }
            })).mo56990Y(BinderC19072b.m92462n1(context), this.f97820c, ModuleDescriptor.MODULE_VERSION);
        } catch (C0198r | RemoteException | NullPointerException unused) {
            return null;
        }
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45544I2(BinderC19072b.m92462n1(this.f97819b), this.f97820c, ModuleDescriptor.MODULE_VERSION);
    }
}
