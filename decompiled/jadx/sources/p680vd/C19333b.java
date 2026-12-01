package p680vd;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.mg0;
import com.google.android.gms.internal.ads.qn0;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19333b extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97748b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f97749c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mg0 f97750d;

    public C19333b(C19454v c19454v, Context context, String str, mg0 mg0Var) {
        this.f97748b = context;
        this.f97749c = str;
        this.f97750d = mg0Var;
        Objects.requireNonNull(c19454v);
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97748b, "rewarded");
        return new BinderC19369g4();
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        return qn0.m54754a(this.f97748b, this.f97749c, this.f97750d);
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45549W1(BinderC19072b.m92462n1(this.f97748b), this.f97749c, this.f97750d, ModuleDescriptor.MODULE_VERSION);
    }
}
