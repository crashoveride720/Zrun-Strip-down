package p680vd;

import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.app.Activity;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ck0;
import com.google.android.gms.internal.ads.fk0;
import com.google.android.gms.internal.ads.gk0;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C19346d extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f97757b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19454v f97758c;

    public C19346d(C19454v c19454v, Activity activity) {
        this.f97757b = activity;
        Objects.requireNonNull(c19454v);
        this.f97758c = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97757b, "ad_overlay");
        return null;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        Activity activity = this.f97757b;
        b40.m46816a(activity);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44200wc)).booleanValue()) {
            C19454v c19454v = this.f97758c;
            return c19454v.m93610p().m46296c(this.f97757b);
        }
        try {
            return ck0.m47815a6(((gk0) C0199s.m915a(activity, "com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl", new InterfaceC0197q() { // from class: vd.c
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    return fk0.m49325a6((IBinder) obj);
                }
            })).mo48752G(BinderC19072b.m92462n1(activity)));
        } catch (C0198r | RemoteException | NullPointerException e10) {
            C19454v c19454v2 = this.f97758c;
            c19454v2.m93612r(al0.m46323c(this.f97757b.getApplicationContext()));
            c19454v2.m93611q().mo46331b(e10, "ClientApiBroker.createAdOverlay");
            return null;
        }
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.zzf(BinderC19072b.m92462n1(this.f97757b));
    }
}
