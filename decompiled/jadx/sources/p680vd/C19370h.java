package p680vd;

import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.ip0;
import com.google.android.gms.internal.ads.jp0;
import com.google.android.gms.internal.ads.mg0;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C19370h extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97800b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mg0 f97801c;

    public C19370h(C19454v c19454v, Context context, mg0 mg0Var) {
        this.f97800b = context;
        this.f97801c = mg0Var;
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
        Context context = this.f97800b;
        try {
            return ((jp0) C0199s.m915a(context, "com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl", new InterfaceC0197q() { // from class: vd.g
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    return ip0.m50801a6((IBinder) obj);
                }
            })).mo50402Y(BinderC19072b.m92462n1(context), this.f97801c, ModuleDescriptor.MODULE_VERSION);
        } catch (C0198r | RemoteException | NullPointerException unused) {
            return null;
        }
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45556m2(BinderC19072b.m92462n1(this.f97800b), this.f97801c, ModuleDescriptor.MODULE_VERSION);
    }
}
