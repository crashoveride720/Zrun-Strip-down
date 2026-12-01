package p680vd;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.mg0;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C19388k extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97821b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zzr f97822c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f97823d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ mg0 f97824e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19454v f97825f;

    public C19388k(C19454v c19454v, Context context, zzr zzrVar, String str, mg0 mg0Var) {
        this.f97821b = context;
        this.f97822c = zzrVar;
        this.f97823d = str;
        this.f97824e = mg0Var;
        Objects.requireNonNull(c19454v);
        this.f97825f = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97821b, "banner");
        return new BinderC19338b4();
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        return this.f97825f.m93606l().m93582c(this.f97821b, this.f97822c, this.f97823d, this.f97824e, 1);
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45548S3(BinderC19072b.m92462n1(this.f97821b), this.f97822c, this.f97823d, this.f97824e, ModuleDescriptor.MODULE_VERSION);
    }
}
