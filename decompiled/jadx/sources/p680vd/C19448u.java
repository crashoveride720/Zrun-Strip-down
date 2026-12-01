package p680vd;

import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.a80;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.w70;
import com.google.android.gms.internal.ads.z70;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C19448u extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FrameLayout f97890b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FrameLayout f97891c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f97892d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19454v f97893e;

    public C19448u(C19454v c19454v, FrameLayout frameLayout, FrameLayout frameLayout2, Context context) {
        this.f97890b = frameLayout;
        this.f97891c = frameLayout2;
        this.f97892d = context;
        Objects.requireNonNull(c19454v);
        this.f97893e = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97892d, "native_ad_view_delegate");
        return new BinderC19357e4();
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        Context context = this.f97892d;
        b40.m46816a(context);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44200wc)).booleanValue()) {
            C19454v c19454v = this.f97893e;
            return c19454v.m93609o().m52163c(this.f97892d, this.f97890b, this.f97891c);
        }
        try {
            return w70.m57274a6(((a80) C0199s.m915a(context, "com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl", new InterfaceC0197q() { // from class: vd.t
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    return z70.m58553a6((IBinder) obj);
                }
            })).mo46066U2(BinderC19072b.m92462n1(context), BinderC19072b.m92462n1(this.f97890b), BinderC19072b.m92462n1(this.f97891c), ModuleDescriptor.MODULE_VERSION));
        } catch (C0198r | RemoteException | NullPointerException e10) {
            C19454v c19454v2 = this.f97893e;
            c19454v2.m93612r(al0.m46323c(this.f97892d));
            c19454v2.m93611q().mo46331b(e10, "ClientApiBroker.createNativeAdViewDelegate");
            return null;
        }
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45554d3(BinderC19072b.m92462n1(this.f97890b), BinderC19072b.m92462n1(this.f97891c));
    }
}
