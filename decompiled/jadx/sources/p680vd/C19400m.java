package p680vd;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.mg0;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C19400m extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97834b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zzr f97835c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f97836d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ mg0 f97837e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19454v f97838f;

    public C19400m(C19454v c19454v, Context context, zzr zzrVar, String str, mg0 mg0Var) {
        this.f97834b = context;
        this.f97835c = zzrVar;
        this.f97836d = str;
        this.f97837e = mg0Var;
        Objects.requireNonNull(c19454v);
        this.f97838f = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97834b, "interstitial");
        return new BinderC19338b4();
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        return this.f97838f.m93606l().m93582c(this.f97834b, this.f97835c, this.f97836d, this.f97837e, 2);
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45545L4(BinderC19072b.m92462n1(this.f97834b), this.f97835c, this.f97836d, this.f97837e, ModuleDescriptor.MODULE_VERSION);
    }
}
