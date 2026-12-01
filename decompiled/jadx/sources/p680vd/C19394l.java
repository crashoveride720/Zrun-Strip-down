package p680vd;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.mg0;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C19394l extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97827b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zzr f97828c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f97829d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ mg0 f97830e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19454v f97831f;

    public C19394l(C19454v c19454v, Context context, zzr zzrVar, String str, mg0 mg0Var) {
        this.f97827b = context;
        this.f97828c = zzrVar;
        this.f97829d = str;
        this.f97830e = mg0Var;
        Objects.requireNonNull(c19454v);
        this.f97831f = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97827b, "app_open");
        return new BinderC19338b4();
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        return this.f97831f.m93606l().m93582c(this.f97827b, this.f97828c, this.f97829d, this.f97830e, 4);
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45555i5(BinderC19072b.m92462n1(this.f97827b), this.f97828c, this.f97829d, this.f97830e, ModuleDescriptor.MODULE_VERSION);
    }
}
